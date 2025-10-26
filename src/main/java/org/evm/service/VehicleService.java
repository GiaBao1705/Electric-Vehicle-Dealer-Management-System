package org.evm.service;

import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.dto.request.UpdateVehicleRequest;
import org.evm.domain.dto.request.VehicleSearchRequest;
import org.evm.domain.dto.response.VehicleResponse;
import org.evm.domain.dto.response.VehicleResponse2;
import org.evm.lib.api.ApiResponse;

import java.util.List;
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

}
