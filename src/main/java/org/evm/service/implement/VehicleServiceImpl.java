package org.evm.service.implement;

import lombok.RequiredArgsConstructor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.entity.Manufacturer;
import org.evm.domain.entity.Vehicle;
import org.evm.domain.entity.VehicleModel;
import org.evm.repository.ManufacturerRepository;
import org.evm.repository.VehicleModelRepository;
import org.evm.repository.VehicleRepository;
import org.evm.service.VehicleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleModelRepository vehicleModelRepository;
    private final ManufacturerRepository manufacturerRepository;

    @Override
    @Transactional
    public Vehicle createVehicle(CreateVehicleRequest request) {
        // Kiểm tra trùng VIN
        if (vehicleRepository.existsByVin(request.getVin())) {
            throw new RuntimeException("Vehicle with VIN '" + request.getVin() + "' already exists");
        }

        // Lấy model
        VehicleModel model = vehicleModelRepository.findById(request.getModelId())
                .orElseThrow(() -> new RuntimeException("VehicleModel not found"));

        // Lấy VinFast manufacturer
        Manufacturer vinfast = manufacturerRepository.findByNameIgnoreCase("VinFast")
                .orElseThrow(() -> new RuntimeException("VinFast manufacturer not found"));

        // Parse status
        VehicleStatus status = VehicleStatus.valueOf(
                request.getStatus() != null ? request.getStatus().toUpperCase() : "NEW"
        );

        // Tạo vehicle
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

        return vehicleRepository.save(vehicle);
    }
}
