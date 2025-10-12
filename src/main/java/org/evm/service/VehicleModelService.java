package org.evm.service;


import org.evm.domain.dto.request.CreateVehicleModelRequest;
import org.evm.domain.entity.VehicleModel;

public interface VehicleModelService {
    VehicleModel createVehicleModel(CreateVehicleModelRequest request);
}

