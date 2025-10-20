package org.evm.service.implement;

import lombok.RequiredArgsConstructor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.dto.request.UpdateVehicleRequest;
import org.evm.domain.dto.response.VehicleResponse;
import org.evm.domain.entity.Manufacturer;
import org.evm.domain.entity.Vehicle;
import org.evm.domain.entity.VehicleModel;
import org.evm.lib.api.ApiResponse;
import org.evm.repository.ManufacturerRepository;
import org.evm.repository.VehicleModelRepository;
import org.evm.repository.VehicleRepository;
import org.evm.service.VehicleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

        Manufacturer vinfast = manufacturerRepository.findByNameIgnoreCase("VinFast")
                .orElseThrow(() -> new RuntimeException("VinFast manufacturer not found"));


        VehicleStatus status = VehicleStatus.valueOf(
                request.getStatus() != null ? request.getStatus().toUpperCase() : "NEW"
        );


        Vehicle vehicle = Vehicle.builder()
                .vin(request.getVin())
                .code(request.getCode())
                .mfgDate(request.getMfgDate())
                .price(request.getPrice())
                .batteryKwh(request.getBatteryKwh())
                .rangeKm(request.getRangeKm())
                .seat(request.getSeat())
                .baseWarrantyMonths(request.getBaseWarrantyMonths())
                .color(request.getColor())
                .status(status)
                .model(model)
                .manufacturer(vinfast)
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

        if (request.getColor() != null) vehicle.setColor(request.getColor());
        if (request.getStatus() != null)
            vehicle.setStatus(VehicleStatus.valueOf(request.getStatus().toUpperCase()));
        if (request.getPrice() != null) vehicle.setPrice(request.getPrice());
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
                .color(vehicle.getColor())
                .status(vehicle.getStatus().name())
                .rangeKm(vehicle.getRangeKm())
                .seat(vehicle.getSeat())
                .batteryKwh(vehicle.getBatteryKwh())
                .price(vehicle.getPrice() != null ? vehicle.getPrice().doubleValue() : null)
                .modelName(vehicle.getModel() != null ? vehicle.getModel().getName() : null)
                .manufacturerName(vehicle.getManufacturer() != null ? vehicle.getManufacturer().getName() : null)
                .build();
    }
}
