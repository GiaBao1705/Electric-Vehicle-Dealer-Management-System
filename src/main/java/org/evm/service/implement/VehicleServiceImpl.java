package org.evm.service.implement;

import lombok.RequiredArgsConstructor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.dto.request.UpdateVehicleRequest;
import org.evm.domain.dto.response.VehicleResponse;
import org.evm.domain.dto.response.VehicleResponse2;
import org.evm.domain.entity.Vehicle;
import org.evm.domain.entity.VehicleModel;
import org.evm.lib.api.ApiResponse;
import org.evm.repository.ManufacturerRepository;
import org.evm.repository.VehicleModelRepository;
import org.evm.repository.VehicleRepository;
import org.evm.service.VehicleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.evm.domain.constant.VehicleColor;


import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleModelRepository vehicleModelRepository;
    private final ManufacturerRepository manufacturerRepository;

    @Override
    @Transactional
    public ApiResponse<VehicleResponse> createVehicle(CreateVehicleRequest request) {

        if (vehicleRepository.existsByVin(request.getVin())) {
            throw new RuntimeException("Vehicle with VIN '" + request.getVin() + "' already exists");
        }

        VehicleModel model = vehicleModelRepository.findById(request.getModelId())
                .orElseThrow(() -> new RuntimeException("VehicleModel not found"));


        Vehicle vehicle = Vehicle.builder()
                .vin(request.getVin())
                .mfgDate(request.getMfgDate())
                .batteryKwh(request.getBatteryKwh())
                .rangeKm(request.getRangeKm())
                .seat(request.getSeat())
                .baseWarrantyMonths(request.getBaseWarrantyMonths())
                .color(VehicleColor.valueOf(request.getColor().toUpperCase()))
                .model(model)
                .status(VehicleStatus.IN_FACTORY)
                .build();

        Vehicle saved = vehicleRepository.save(vehicle);

        return ApiResponse.<VehicleResponse>builder()
                .success(true)
                .message("Vehicle created successfully")
                .data(toResponse(saved))
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse2> getVehicleByModelId(UUID modelId) {
        return vehicleRepository.getVehicleByModelId(modelId);
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse> getAll() {
        return vehicleRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getById(UUID id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));

        return toResponse(vehicle);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse> getVehiclesInStock(UUID dealerId) {
        // Lọc theo đại lý và trạng thái IN_STOCK
        List<Vehicle> vehicles = vehicleRepository.findByCurrentDealer_IdAndStatus(dealerId, VehicleStatus.IN_STOCK);
        return vehicles.stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional
    public VehicleResponse updateVehicle(UpdateVehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + request.getId()));

        if (request.getColor() != null) {
            vehicle.setColor(VehicleColor.valueOf(request.getColor().toUpperCase()));
        }
        if (request.getStatus() != null)
            vehicle.setStatus(VehicleStatus.valueOf(request.getStatus().toUpperCase()));
        if (request.getRangeKm() != null) vehicle.setRangeKm(request.getRangeKm());

        return toResponse(vehicleRepository.save(vehicle));
    }

    @Override
    @Transactional
    public void deleteVehicle(UUID id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
        vehicleRepository.delete(vehicle);
    }

    private VehicleResponse toResponse(Vehicle vehicle) {
        return VehicleResponse.builder()
                .id(vehicle.getId())
                .vin(vehicle.getVin())
                .code(vehicle.getCode())
                .color(vehicle.getColor() != null ? vehicle.getColor().name() : null)
                .status(vehicle.getStatus().name())
                .rangeKm(vehicle.getRangeKm())
                .seat(vehicle.getSeat())
                .batteryKwh(vehicle.getBatteryKwh())
                .modelName(vehicle.getModel() != null ? vehicle.getModel().getName() : null)
                .dealerId(vehicle.getCurrentDealer() != null ? vehicle.getCurrentDealer().getId() : null)
                .build();
    }
}
