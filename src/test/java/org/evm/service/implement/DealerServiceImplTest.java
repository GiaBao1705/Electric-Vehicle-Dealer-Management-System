package org.evm.service.implement;

import org.evm.domain.dto.request.CreateDealerRequest;
import org.evm.domain.dto.request.UpdateDealerRequest;
import org.evm.domain.dto.response.DealerResponse;
import org.evm.domain.entity.Dealer;
import org.evm.domain.entity.Manufacturer;
import org.evm.domain.entity.Promotion;
import org.evm.repository.DealerRepository;
import org.evm.repository.ManufacturerRepository;
import org.evm.repository.PromotionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DealerServiceImplTest {

    @Mock
    private DealerRepository dealerRepository;

    @Mock
    private ManufacturerRepository manufacturerRepository;

    @Mock
    private PromotionRepository promotionRepository;

    @InjectMocks
    private DealerServiceImpl dealerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create_success() {
        CreateDealerRequest req = new CreateDealerRequest();
        req.setCode("D001");
        req.setName("Dealer One");
        req.setPhone("123");
        req.setEmail("a@b.com");
        req.setAddress("Addr");
        req.setManufacturerId(10L);

        when(dealerRepository.findByCode("D001")).thenReturn(Optional.empty());
        Manufacturer m = Manufacturer.builder().code("M").name("M").country("C").active(true).build();
        setManufacturerId(m, 10L);
        when(manufacturerRepository.findById(10L)).thenReturn(Optional.of(m));
        Dealer saved = Dealer.builder().code("D001").name("Dealer One").phone("123").email("a@b.com").address("Addr").manufacturer(m).build();
        setDealerId(saved, UUID.randomUUID());
        when(dealerRepository.save(any(Dealer.class))).thenReturn(saved);

        DealerResponse resp = dealerService.create(req);
        assertNotNull(resp);
        assertEquals("Dealer One", resp.getName());
    }

    @Test
    void create_duplicateCode_throws() {
        CreateDealerRequest req = new CreateDealerRequest();
        req.setCode("D001");
        when(dealerRepository.findByCode("D001")).thenReturn(Optional.of(new Dealer()));
        assertThrows(EntityExistsException.class, () -> dealerService.create(req));
    }

    @Test
    void create_manufacturerNotFound_throws() {
        CreateDealerRequest req = new CreateDealerRequest();
        req.setCode("D100");
        req.setName("Dealer X");
        req.setPhone("000");
        req.setEmail("x@x.com");
        req.setAddress("Addr");
        req.setManufacturerId(999L);

        when(dealerRepository.findByCode("D100")).thenReturn(Optional.empty());
        when(manufacturerRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> dealerService.create(req));
    }

    @Test
    void findAll_returnsList() {
        Dealer d = Dealer.builder().code("D001").name("N").build();
        setDealerId(d, UUID.randomUUID());
        when(dealerRepository.findAll()).thenReturn(List.of(d));
        List<DealerResponse> list = dealerService.findAll();
        assertEquals(1, list.size());
        assertEquals("N", list.get(0).getName());
    }

    @Test
    void findById_found() {
        UUID id = UUID.randomUUID();
        Dealer d = Dealer.builder().code("D001").name("N").build();
        setDealerId(d, id);
        when(dealerRepository.findById(id)).thenReturn(Optional.of(d));
        DealerResponse resp = dealerService.findById(id);
        assertEquals("N", resp.getName());
    }

    @Test
    void findById_notFound_throws() {
        UUID id = UUID.randomUUID();
        when(dealerRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> dealerService.findById(id));
    }

    @Test
    void update_success_changeCodeAndPromotion() {
        UUID id = UUID.randomUUID();
        Dealer existing = Dealer.builder().code("D001").name("Old").phone("1").email("x@x").address("A").build();
        setDealerId(existing, id);
        when(dealerRepository.findById(id)).thenReturn(Optional.of(existing));

        UpdateDealerRequest req = new UpdateDealerRequest();
        req.setCode("D002");
        req.setName("New");
        req.setPhone("2");
        req.setEmail("y@y");
        req.setAddress("B");
        UUID promoId = UUID.randomUUID();
        req.setPromotionId(promoId);

        when(dealerRepository.findByCode("D002")).thenReturn(Optional.empty());
        Promotion p = new Promotion();
        setPromotionId(p, promoId);
        when(promotionRepository.findById(promoId)).thenReturn(Optional.of(p));

        when(dealerRepository.save(any(Dealer.class))).thenAnswer(inv -> inv.getArgument(0));

        var resp = dealerService.update(id, req);
        assertEquals("D002", existing.getCode());
        assertEquals("New", existing.getName());
        assertNotNull(existing.getPromotion());
    }

    @Test
    void update_duplicateCode_throws() {
        UUID id = UUID.randomUUID();
        Dealer existing = Dealer.builder().code("D001").build();
        setDealerId(existing, id);
        when(dealerRepository.findById(id)).thenReturn(Optional.of(existing));
        UpdateDealerRequest req = new UpdateDealerRequest();
        req.setCode("D002");
        when(dealerRepository.findByCode("D002")).thenReturn(Optional.of(new Dealer()));
        assertThrows(EntityExistsException.class, () -> dealerService.update(id, req));
    }

    @Test
    void update_removePromotion_whenNull() {
        UUID id = UUID.randomUUID();
        Dealer existing = Dealer.builder().code("D001").build();
        setDealerId(existing, id);
        Promotion p = new Promotion();
        setPromotionId(p, UUID.randomUUID());
        existing.setPromotion(p);
        when(dealerRepository.findById(id)).thenReturn(Optional.of(existing));

        UpdateDealerRequest req = new UpdateDealerRequest();
        req.setCode("D001");
        req.setPromotionId(null);

        when(dealerRepository.save(any(Dealer.class))).thenAnswer(inv -> inv.getArgument(0));

        var resp = dealerService.update(id, req);
        assertNull(existing.getPromotion());
    }

    @Test
    void update_notFound_throws() {
        UUID id = UUID.randomUUID();
        when(dealerRepository.findById(id)).thenReturn(Optional.empty());
        UpdateDealerRequest req = new UpdateDealerRequest();
        assertThrows(EntityNotFoundException.class, () -> dealerService.update(id, req));
    }

    // Helpers to set private id fields (id is declared on BaseUUIDEntity for Dealer and Promotion)
    private void setDealerId(Dealer dealer, UUID id) {
        try {
            var f = dealer.getClass().getSuperclass().getDeclaredField("id");
            f.setAccessible(true);
            f.set(dealer, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setManufacturerId(Manufacturer m, Long id) {
        try {
            var f = m.getClass().getSuperclass().getDeclaredField("id");
            f.setAccessible(true);
            f.set(m, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setPromotionId(Promotion p, UUID id) {
        try {
            var f = p.getClass().getSuperclass().getDeclaredField("id");
            f.setAccessible(true);
            f.set(p, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
