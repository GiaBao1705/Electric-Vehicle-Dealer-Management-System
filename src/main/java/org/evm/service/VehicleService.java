package org.evm.service;

import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.entity.Vehicle;

public interface VehicleService {
    Vehicle createVehicle(CreateVehicleRequest request);
}
