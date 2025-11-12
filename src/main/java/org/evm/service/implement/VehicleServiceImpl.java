package org.evm.service.implement;

import lombok.RequiredArgsConstructor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.dto.request.UpdateVehicleRequest;
import org.evm.domain.dto.request.VehicleSearchRequest;
import org.evm.domain.dto.response.VehicleResponse;
import org.evm.domain.dto.response.VehicleResponse2;
import org.evm.domain.entity.Vehicle;
import org.evm.domain.entity.VehicleModel;
import org.evm.lib.api.ApiResponse;
import org.evm.repository.ManufacturerRepository;
import org.evm.repository.VehicleModelRepository;
import org.evm.repository.VehicleRepository;
import org.evm.service.VehicleService;
import org.evm.specification.VehicleSpecification;
import org.evm.util.GenarateVehicleCodeUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleVersion;

import java.awt.print.Pageable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleModelRepository vehicleModelRepository;
    private final ManufacturerRepository manufacturerRepository;


    @Override
    @Transactional
    public VehicleResponse createVehicle(CreateVehicleRequest request) {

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
                .color(request.getColor())
                .version(request.getVersion())
                .model(model)
                .status(VehicleStatus.IN_FACTORY)
                .build();

        String code = GenarateVehicleCodeUtils.generateCode(
                model.getName(),
                request.getColor(),
                request.getVersion()
        );
        vehicle.setCode(code);

        Vehicle saved = vehicleRepository.save(vehicle);

        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse2> getVehicleByModelId(UUID modelId) {
        // Cách 1: Dùng method naming - fetch data rồi group ở Java
        // List<Vehicle> vehicles = vehicleRepository.findByModel_IdAndStatus(modelId,
        // VehicleStatus.IN_FACTORY);
        // return groupVehiclesToResponse2(vehicles);

        // Cách 2: Dùng JPQL Query - Performance tốt hơn (GROUP BY ở DB)
        return vehicleRepository.getVehicleCountsByModelIdAndStatus(modelId, VehicleStatus.IN_FACTORY);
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
            vehicle.setColor(VehicleColor.valueOf(request.getColor().name().toUpperCase()));
        }
        if (request.getStatus() != null)
            vehicle.setStatus(VehicleStatus.valueOf(request.getStatus().name().toUpperCase()));
        if (request.getRangeKm() != null)
            vehicle.setRangeKm(request.getRangeKm());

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
                .color(vehicle.getColor() != null ? vehicle.getColor() : null)
                .status(vehicle.getStatus().name())
                .rangeKm(vehicle.getRangeKm())
                .seat(vehicle.getSeat())
                .batteryKwh(vehicle.getBatteryKwh())
                .modelName(vehicle.getModel() != null ? vehicle.getModel().getName() : null)
                .dealerId(vehicle.getCurrentDealer() != null ? vehicle.getCurrentDealer().getId() : null)
                .build();
    }

    /**
     * Helper method: Group vehicles by color and version, then count
     * Sử dụng khi dùng method naming convention thay vì JPQL query
     */
    private List<VehicleResponse2> groupVehiclesToResponse2(List<Vehicle> vehicles) {
        return vehicles.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        v -> new VehicleGroupKey(
                                v.getModel().getId(),
                                v.getModel().getName(),
                                v.getColor(),
                                v.getVersion()),
                        java.util.stream.Collectors.counting()))
                .entrySet().stream()
                .map(entry -> new VehicleResponse2(
                        entry.getKey().modelId,
                        entry.getKey().modelName,
                        entry.getKey().color,
                        entry.getKey().version,
                        entry.getValue()))
                .toList();
    }

    /**
     * Inner class để làm key cho grouping
     */
    private record VehicleGroupKey(
            UUID modelId,
            String modelName,
            VehicleColor color,
            VehicleVersion version) {
    }

    /**
     * Dynamic search using Specification API
     * Example: Search vehicles with multiple optional filters
     */
    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse> searchVehicles(VehicleSearchRequest request) {
        // Build specification từ request
        Specification<Vehicle> spec = VehicleSpecification.hasModelId(request.getModelId())
                .and(VehicleSpecification.hasStatus(request.getStatus()))
                .and(VehicleSpecification.hasColor(request.getColor()))
                .and(VehicleSpecification.hasVersion(request.getVersion()))
                .and(VehicleSpecification.hasVin(request.getVin()))
                .and(VehicleSpecification.vinContains(request.getVinContains()))
                .and(VehicleSpecification.hasMinRangeKm(request.getMinRangeKm()))
                .and(VehicleSpecification.hasDealerId(request.getDealerId()))
                // .and(VehicleSpecification.hasStatusIn(request.getStatuses()))
                .and(VehicleSpecification.hasManufacturerName(request.getManufacturerName()));

        // Execute query
        List<Vehicle> vehicles = vehicleRepository.findAll(spec);

        // Convert to response DTO
        return vehicles.stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VehicleResponse> listDealerVehicles(UUID dealerId,
                                                    VehicleStatus status,
                                                    String q,
                                                    Pageable pageable) {
        var page = vehicleRepository.searchAtDealer(dealerId, status, q, pageable);
        return page.map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> countDealerVehiclesByStatus(UUID dealerId) {
        var rows = vehicleRepository.countByStatusAtDealer(dealerId);

        Map<String, Long> map = new LinkedHashMap<>();
        // đảm bảo đủ key cho FE
        map.put("IN_STOCK", 0L);
        map.put("RESERVED", 0L);
        map.put("SOLD", 0L);

        for (Object[] r : rows) {
            var st = (VehicleStatus) r[0];
            var count = (Long) r[1];
            map.put(st.name(), count);
        }
        return map;
    }
}
