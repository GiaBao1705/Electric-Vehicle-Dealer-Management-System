package org.evm.service.implement;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.evm.domain.dto.request.CreateInventoryRequest;
import org.evm.domain.dto.request.UpdateInventoryRequest;
import org.evm.domain.dto.response.InventoryResponse;
import org.evm.domain.entity.Dealer;
import org.evm.domain.entity.Inventory;
import org.evm.domain.entity.Vehicle;
import org.evm.repository.DealerRepository;
import org.evm.repository.InventoryRepository;
import org.evm.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class InventoryServiceImplTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private DealerRepository dealerRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private UUID dealerId;
    private UUID vehicleId;
    private UUID inventoryId;
    private Dealer dealer;
    private Vehicle vehicle;
    private Inventory inventory;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        dealerId = UUID.randomUUID();
        vehicleId = UUID.randomUUID();
        inventoryId = UUID.randomUUID();

        dealer = Dealer.builder()
                .code("D001")
                .name("Test Dealer")
                .build();
        setDealerId(dealer, dealerId);

        vehicle = Vehicle.builder()
                .vin("VIN123456")
                .code("V001")
                .build();
        setVehicleId(vehicle, vehicleId);

        inventory = Inventory.builder()
                .name("Test Inventory")
                .quantity(10)
                .minLevel(5)
                .maxLevel(20)
                .dealer(dealer)
                .vehicles(vehicle)
                .build();
        setInventoryId(inventory, inventoryId);
    }

    @Test
    void create_success() {
        CreateInventoryRequest request = CreateInventoryRequest.builder()
                .name("New Inventory")
                .quantity(15)
                .minLevel(5)
                .maxLevel(25)
                .dealerId(dealerId)
                .vehicleId(vehicleId)
                .build();

        when(inventoryRepository.findByDealerIdAndVehiclesId(dealerId, vehicleId)).thenReturn(Optional.empty());
        when(dealerRepository.findById(dealerId)).thenReturn(Optional.of(dealer));
        when(vehicleRepository.findById(vehicleId)).thenReturn(Optional.of(vehicle));
        when(inventoryRepository.save(any(Inventory.class))).thenReturn(inventory);

        InventoryResponse response = inventoryService.create(request);

        assertNotNull(response);
        assertEquals(inventoryId, response.getId());
        verify(inventoryRepository).save(any(Inventory.class));
    }

    @Test
    void create_duplicateInventory_throwsEntityExistsException() {
        CreateInventoryRequest request = CreateInventoryRequest.builder()
                .dealerId(dealerId)
                .vehicleId(vehicleId)
                .quantity(10)
                .build();

        when(inventoryRepository.findByDealerIdAndVehiclesId(dealerId, vehicleId)).thenReturn(Optional.of(inventory));

        assertThrows(EntityExistsException.class, () -> inventoryService.create(request));
        verify(inventoryRepository, never()).save(any());
    }

    @Test
    void create_dealerNotFound_throwsEntityNotFoundException() {
        CreateInventoryRequest request = CreateInventoryRequest.builder()
                .dealerId(dealerId)
                .vehicleId(vehicleId)
                .quantity(10)
                .build();

        when(inventoryRepository.findByDealerIdAndVehiclesId(dealerId, vehicleId)).thenReturn(Optional.empty());
        when(dealerRepository.findById(dealerId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> inventoryService.create(request));
    }

    @Test
    void create_vehicleNotFound_throwsEntityNotFoundException() {
        CreateInventoryRequest request = CreateInventoryRequest.builder()
                .dealerId(dealerId)
                .vehicleId(vehicleId)
                .quantity(10)
                .build();

        when(inventoryRepository.findByDealerIdAndVehiclesId(dealerId, vehicleId)).thenReturn(Optional.empty());
        when(dealerRepository.findById(dealerId)).thenReturn(Optional.of(dealer));
        when(vehicleRepository.findById(vehicleId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> inventoryService.create(request));
    }

    @Test
    void findAll_returnsListOfInventories() {
        when(inventoryRepository.findAll()).thenReturn(List.of(inventory));

        List<InventoryResponse> responses = inventoryService.findAll();

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(inventoryId, responses.get(0).getId());
    }

    @Test
    void findById_found() {
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.of(inventory));

        InventoryResponse response = inventoryService.findById(inventoryId);

        assertNotNull(response);
        assertEquals(inventoryId, response.getId());
        assertEquals("Test Inventory", response.getName());
    }

    @Test
    void findById_notFound_throwsEntityNotFoundException() {
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> inventoryService.findById(inventoryId));
    }

    @Test
    void findByDealerId_success() {
        when(dealerRepository.findById(dealerId)).thenReturn(Optional.of(dealer));
        when(inventoryRepository.findByDealerId(dealerId)).thenReturn(List.of(inventory));

        List<InventoryResponse> responses = inventoryService.findByDealerId(dealerId);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(dealerId, responses.get(0).getDealerId());
    }

    @Test
    void findByDealerId_dealerNotFound_throwsEntityNotFoundException() {
        when(dealerRepository.findById(dealerId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> inventoryService.findByDealerId(dealerId));
    }

    @Test
    void update_success() {
        UpdateInventoryRequest request = UpdateInventoryRequest.builder()
                .name("Updated Inventory")
                .quantity(20)
                .minLevel(10)
                .maxLevel(30)
                .build();

        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.of(inventory));
        when(inventoryRepository.save(any(Inventory.class))).thenReturn(inventory);

        InventoryResponse response = inventoryService.update(inventoryId, request);

        assertNotNull(response);
        assertEquals("Updated Inventory", inventory.getName());
        assertEquals(20, inventory.getQuantity());
        verify(inventoryRepository).save(inventory);
    }

    @Test
    void update_notFound_throwsEntityNotFoundException() {
        UpdateInventoryRequest request = UpdateInventoryRequest.builder()
                .quantity(20)
                .build();

        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> inventoryService.update(inventoryId, request));
    }

    @Test
    void delete_success() {
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.of(inventory));

        inventoryService.delete(inventoryId);

        verify(inventoryRepository).delete(inventory);
    }

    @Test
    void delete_notFound_throwsEntityNotFoundException() {
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> inventoryService.delete(inventoryId));
    }

    // Helper methods to set IDs using reflection
    private void setDealerId(Dealer dealer, UUID id) {
        try {
            var field = dealer.getClass().getSuperclass().getSuperclass().getDeclaredField("id");
            field.setAccessible(true);
            field.set(dealer, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setVehicleId(Vehicle vehicle, UUID id) {
        try {
            var field = vehicle.getClass().getSuperclass().getSuperclass().getDeclaredField("id");
            field.setAccessible(true);
            field.set(vehicle, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setInventoryId(Inventory inventory, UUID id) {
        try {
            var field = inventory.getClass().getSuperclass().getSuperclass().getDeclaredField("id");
            field.setAccessible(true);
            field.set(inventory, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

