package org.evm.service;

import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.dto.request.UpdateVehicleRequest;
import org.evm.domain.dto.request.VehicleSearchRequest;
import org.evm.domain.dto.response.VehicleResponse;
import org.evm.domain.dto.response.VehicleResponse2;
import org.evm.lib.api.ApiResponse;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface VehicleService {
    VehicleResponse createVehicle(CreateVehicleRequest request);

    List<VehicleResponse> getAll();

    VehicleResponse getById(UUID id);

    List<VehicleResponse> getVehiclesInStock(UUID dealerId);

    VehicleResponse updateVehicle(UpdateVehicleRequest request);

    void deleteVehicle(UUID id);

    List<VehicleResponse2> getVehicleByModelId(UUID modelId);

    // Dynamic search using Specification
    List<VehicleResponse> searchVehicles(VehicleSearchRequest searchRequest);

    Page<VehicleResponse> listDealerVehicles(UUID dealerId, VehicleStatus status, String q, Pageable pageable);

    Map<String, Long> countDealerVehiclesByStatus(UUID dealerId);


}
