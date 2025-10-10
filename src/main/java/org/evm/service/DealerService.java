package org.evm.service;

import org.evm.domain.dto.request.DealerRequest;
import org.evm.domain.dto.response.DealerResponse;

import java.util.List;
import java.util.UUID;

public interface DealerService {
    DealerResponse create(DealerRequest request);
    List<DealerResponse> findAll();
    DealerResponse findById(UUID id);
    DealerResponse update(UUID id, DealerRequest request);
}

