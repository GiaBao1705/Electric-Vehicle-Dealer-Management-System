package org.evm.service.implement;


import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateVehicleModelRequest;
import org.evm.domain.entity.Manufacturer;
import org.evm.domain.entity.VehicleModel;
import org.evm.repository.ManufacturerRepository;
import org.evm.repository.VehicleModelRepository;
import org.evm.service.VehicleModelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VehicleModelServiceImpl implements VehicleModelService {

    private final VehicleModelRepository vehicleModelRepository;
    private final ManufacturerRepository manufacturerRepository;

    @Override
    @Transactional
    public VehicleModel createVehicleModel (CreateVehicleModelRequest request) {

        Manufacturer vinfast = manufacturerRepository.findByNameIgnoreCase("VinFast")
                .orElseThrow(() -> new RuntimeException("VinFast manufacturer not found"));

        // Kiểm tra model đã tồn tại chưa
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
                .manufacturer(vinfast)
                .build();

        return vehicleModelRepository.save(model);
    }
}