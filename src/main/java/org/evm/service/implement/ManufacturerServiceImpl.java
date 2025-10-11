package org.evm.service.implement;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateManufacturerRequest;
import org.evm.domain.dto.request.UpdateManufacturerRequest;
import org.evm.domain.dto.response.ManufacturerResponse;
import org.evm.domain.entity.Manufacturer;
import org.evm.repository.ManufacturerRepository;
import org.evm.service.ManufacturerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ManufacturerServiceImpl implements ManufacturerService {

    private final ManufacturerRepository manufacturerRepository;

    @Override
    @Transactional
    public ManufacturerResponse createManufacturer(CreateManufacturerRequest request) {
        // uniqueness check
        manufacturerRepository.findByCode(request.getCode()).ifPresent(m -> {
            throw new IllegalArgumentException("Manufacturer with code " + request.getCode() + " already exists");
        });
        Manufacturer manufacturer = Manufacturer.builder()
                .code(request.getCode())
                .name(request.getName())
                .country(request.getCountry())
                .active(true)
                .build();
        Manufacturer saved = manufacturerRepository.save(manufacturer);
        return toDto(saved);
    }

    @Override
    public List<ManufacturerResponse> getAllManufacturer() {
        return manufacturerRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public ManufacturerResponse getManufacturerById(long id) {
        Manufacturer manufacturer = manufacturerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Manufacturer not found with id: " + id));
        return toDto(manufacturer);
    }

    @Override
    @Transactional
    public ManufacturerResponse updateManufacturer(UpdateManufacturerRequest request) {
        Manufacturer manufacturer = manufacturerRepository.findById(request.getId())
                .orElseThrow(() -> new EntityNotFoundException("Manufacturer not found with id: " + request.getId()));
        if (!manufacturer.getCode().equals(request.getCode())) {
            manufacturerRepository.findByCode(request.getCode()).ifPresent(m -> {
                throw new IllegalArgumentException("Manufacturer with code " + request.getCode() + " already exists");
            });
            manufacturer.setCode(request.getCode());
        }
        manufacturer.setName(request.getName());
        manufacturer.setCountry(request.getCountry());
        Manufacturer updated = manufacturerRepository.save(manufacturer);
        return toDto(updated);
    }

    // Simple mapper inside the service to avoid external dependency and keep this small
    private ManufacturerResponse toDto(Manufacturer m) {
        if (m == null) return null;
        ManufacturerResponse r = new ManufacturerResponse();
        r.id = m.getId();
        r.code = m.getCode();
        r.name = m.getName();
        r.country = m.getCountry();
        r.active = m.isActive();
        r.dealerCount = m.getDealers() != null ? m.getDealers().size() : 0;
        return r;
    }
}
