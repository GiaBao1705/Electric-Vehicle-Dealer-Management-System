package org.evm.service.implement;


import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateVehicleModelRequest;
import org.evm.domain.dto.request.UpdateVehicleModelRequest;
import org.evm.domain.dto.response.VehicleModelResponse;
import org.evm.domain.entity.Manufacturer;
import org.evm.domain.entity.VehicleModel;
import org.evm.lib.api.ApiResponse;
import org.evm.repository.ManufacturerRepository;
import org.evm.repository.VehicleModelRepository;
import org.evm.service.VehicleModelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class VehicleModelServiceImpl implements VehicleModelService {

    private final VehicleModelRepository vehicleModelRepository;
    private final ManufacturerRepository manufacturerRepository;

    @Override
    @Transactional
    public VehicleModel createVehicleModel(CreateVehicleModelRequest request) {
        Manufacturer manufacturer = manufacturerRepository.findById(request.getManufacturerId())
                .orElseThrow(() -> new RuntimeException("Manufacturer not found"));

        boolean exists = vehicleModelRepository.existsByNameIgnoreCase(request.getName());
        if (exists) throw new RuntimeException("Model '" + request.getName() + "' already exists");

        VehicleModel model = VehicleModel.builder()
                .name(request.getName())
                .year(request.getYear())
                .horsepower(request.getHorsepower())
                .version(request.getVersion())
                .rangeKm(request.getRangeKm())
                .batteryCapacity(request.getBatteryCapacity())
                .description(request.getDescription())
                .manufacturer(manufacturer)
                .build();

        return vehicleModelRepository.save(model);
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleModelResponse getById(UUID id) {
        VehicleModel model = vehicleModelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle model not found with id: " + id));
        return toResponse(model);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleModelResponse> getAll() {
        return vehicleModelRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ApiResponse<VehicleModelResponse> update(UUID id, UpdateVehicleModelRequest request) {
        VehicleModel model = vehicleModelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle model not found with id: " + id));

        if (request.getName() != null && !request.getName().isBlank())
            model.setName(request.getName());
        if (request.getYear() != 0)
            model.setYear(request.getYear());
        if (request.getHorsepower() != 0)
            model.setHorsepower(request.getHorsepower());
        if (request.getVersion() != null)
            model.setVersion(request.getVersion());
        if (request.getRangeKm() != null)
            model.setRangeKm(request.getRangeKm());
        if (request.getBatteryCapacity() != null)
            model.setBatteryCapacity(request.getBatteryCapacity());
        if (request.getDescription() != null)
            model.setDescription(request.getDescription());

        if (request.getManufacturerId() != null) {
            Manufacturer manufacturer = manufacturerRepository.findById((request.getManufacturerId()))
                    .orElseThrow(() -> new RuntimeException("Manufacturer not found"));
            model.setManufacturer(manufacturer);
        }

        VehicleModel updated = vehicleModelRepository.save(model);
        return ApiResponse.<VehicleModelResponse>builder()
                .success(true)
                .message("Update VehicleModel successful")
                .data(toResponse(updated))
                .build();
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        VehicleModel model = vehicleModelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle model not found with id: " + id));
        vehicleModelRepository.delete(model);
    }

    private VehicleModelResponse toResponse(VehicleModel model) {
        return VehicleModelResponse.builder()
                .id(model.getId())
                .name(model.getName())
                .year(model.getYear())
                .horsepower(model.getHorsepower())
                .version(model.getVersion())
                .rangeKm(model.getRangeKm())
                .batteryCapacity(model.getBatteryCapacity())
                .description(model.getDescription())
                .manufacturerId(model.getManufacturer().getId())
                .manufacturerName(model.getManufacturer().getName())
                .build();
    }
}
