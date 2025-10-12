package org.evm.service.implement;

import org.evm.domain.dto.request.CreateManufacturerRequest;
import org.evm.domain.dto.request.UpdateManufacturerRequest;
import org.evm.domain.dto.response.ManufacturerResponse;
import org.evm.domain.entity.Manufacturer;
import org.evm.repository.ManufacturerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ManufacturerServiceImplTest {
    @Mock
    private ManufacturerRepository manufacturerRepository;

    @InjectMocks
    private ManufacturerServiceImpl manufacturerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createManufacturer_success() {
        CreateManufacturerRequest request = new CreateManufacturerRequest();
        request.setCode("M001");
        request.setName("Test Manufacturer");
        request.setCountry("Country");

        when(manufacturerRepository.findByCode("M001")).thenReturn(Optional.empty());
        Manufacturer manufacturer = Manufacturer.builder()
                .code("M001").name("Test Manufacturer").country("Country").active(true).build();
        Manufacturer saved = Manufacturer.builder()
                .code("M001").name("Test Manufacturer").country("Country").active(true).build();
        setId(saved, 1L);
        when(manufacturerRepository.save(any(Manufacturer.class))).thenReturn(saved);

        ManufacturerResponse response = manufacturerService.createManufacturer(request);
        assertEquals("M001", response.code);
        assertEquals("Test Manufacturer", response.name);
        assertEquals("Country", response.country);
        assertTrue(response.active);
    }

    @Test
    void createManufacturer_duplicateCode_throwsException() {
        CreateManufacturerRequest request = new CreateManufacturerRequest();
        request.setCode("M001");
        when(manufacturerRepository.findByCode("M001")).thenReturn(Optional.of(new Manufacturer()));
        assertThrows(IllegalArgumentException.class, () -> manufacturerService.createManufacturer(request));
    }

    @Test
    void getAllManufacturer_returnsList() {
        Manufacturer manufacturer = Manufacturer.builder().code("M001").name("Test").country("C").active(true).build();
        setId(manufacturer, 1L);
        when(manufacturerRepository.findAll()).thenReturn(List.of(manufacturer));
        List<ManufacturerResponse> result = manufacturerService.getAllManufacturer();
        assertEquals(1, result.size());
        assertEquals("M001", result.get(0).code);
    }

    @Test
    void getManufacturerById_found() {
        Manufacturer manufacturer = Manufacturer.builder().code("M001").name("Test").country("C").active(true).build();
        setId(manufacturer, 1L);
        when(manufacturerRepository.findById(1L)).thenReturn(Optional.of(manufacturer));
        ManufacturerResponse response = manufacturerService.getManufacturerById(1L);
        assertEquals("M001", response.code);
    }

    @Test
    void getManufacturerById_notFound() {
        when(manufacturerRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> manufacturerService.getManufacturerById(1L));
    }

    @Test
    void updateManufacturer_success() {
        Manufacturer manufacturer = Manufacturer.builder().code("M001").name("Test").country("C").active(true).build();
        setId(manufacturer, 1L);
        UpdateManufacturerRequest request = new UpdateManufacturerRequest();
        request.setCode("M002");
        request.setName("Updated");
        request.setCountry("NewC");
        when(manufacturerRepository.findById(1L)).thenReturn(Optional.of(manufacturer));
        when(manufacturerRepository.findByCode("M002")).thenReturn(Optional.empty());
        when(manufacturerRepository.save(any(Manufacturer.class))).thenReturn(manufacturer);
        ManufacturerResponse response = manufacturerService.updateManufacturer(1L, request);
        assertEquals("M002", manufacturer.getCode());
        assertEquals("Updated", manufacturer.getName());
        assertEquals("NewC", manufacturer.getCountry());
    }

    @Test
    void updateManufacturer_duplicateCode_throwsException() {
        Manufacturer manufacturer = Manufacturer.builder().code("M001").name("Test").country("C").active(true).build();
        setId(manufacturer, 1L);
        UpdateManufacturerRequest request = new UpdateManufacturerRequest();
        request.setCode("M002");
        request.setName("Updated");
        request.setCountry("NewC");
        when(manufacturerRepository.findById(1L)).thenReturn(Optional.of(manufacturer));
        when(manufacturerRepository.findByCode("M002")).thenReturn(Optional.of(new Manufacturer()));
        assertThrows(IllegalArgumentException.class, () -> manufacturerService.updateManufacturer(1L, request));
    }

    @Test
    void updateManufacturer_notFound_throwsException() {
        UpdateManufacturerRequest request = new UpdateManufacturerRequest();
        request.setCode("M001");
        when(manufacturerRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> manufacturerService.updateManufacturer(1L, request));
    }

    // Helper method to set private id field via reflection
    private void setId(Manufacturer manufacturer, Long id) {
        try {
            java.lang.reflect.Field idField = manufacturer.getClass().getSuperclass().getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(manufacturer, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
