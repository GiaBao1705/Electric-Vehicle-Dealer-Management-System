package org.evm.service;

import org.evm.domain.dto.request.CreateDealerRequest;
import org.evm.domain.dto.request.UpdateDealerRequest;
import org.evm.domain.dto.response.DealerResponse;

import java.util.List;
import java.util.UUID;

public interface DealerService {
    DealerResponse create(CreateDealerRequest request);

    List<DealerResponse> findAll();

    DealerResponse findById(UUID id);

    DealerResponse update(UUID id, UpdateDealerRequest request);
}
