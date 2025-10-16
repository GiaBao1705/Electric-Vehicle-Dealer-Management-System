package org.evm.service;


import org.evm.domain.dto.request.CreateVehicleModelRequest;
import org.evm.domain.dto.request.UpdateVehicleModelRequest;
import org.evm.domain.dto.response.VehicleModelResponse;
import org.evm.domain.entity.VehicleModel;
import org.evm.lib.api.ApiResponse;

import java.util.List;
import java.util.UUID;

public interface VehicleModelService {
    VehicleModel createVehicleModel(CreateVehicleModelRequest request);
    VehicleModelResponse getById(UUID id);
    List<VehicleModelResponse> getAll();
    ApiResponse<VehicleModelResponse> update(UUID id, UpdateVehicleModelRequest request);
    void delete(UUID id);
}

