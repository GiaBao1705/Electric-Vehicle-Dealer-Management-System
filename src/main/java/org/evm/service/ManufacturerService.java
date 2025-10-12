package org.evm.service;

import org.evm.domain.dto.request.CreateManufacturerRequest;
import org.evm.domain.dto.request.UpdateManufacturerRequest;
import org.evm.domain.dto.response.ManufacturerResponse;

import java.util.List;

public interface ManufacturerService {
    ManufacturerResponse createManufacturer(CreateManufacturerRequest request);

    List<ManufacturerResponse> getAllManufacturer();

    ManufacturerResponse getManufacturerById(long id);

    ManufacturerResponse updateManufacturer(long id, UpdateManufacturerRequest request);
}
