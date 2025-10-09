package org.evm.service;

import org.evm.domain.dto.request.DealerRequest;
import org.evm.domain.dto.response.DealerResponse;
import org.evm.lib.base.dto.BaseResponse;

import java.util.List;
import java.util.UUID;

public interface DealerService {
    BaseResponse<DealerResponse> create(DealerRequest request);
    BaseResponse<List<DealerResponse>> findAll();
    BaseResponse<DealerResponse> findById(UUID id);
    BaseResponse<DealerResponse> update(UUID id, DealerRequest request);
}

