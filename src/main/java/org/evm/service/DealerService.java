package org.evm.service;

import org.evm.domain.dto.dealer.request.DealerRequest;
import org.evm.domain.dto.dealer.response.DealerDto;
import org.evm.lib.base.dto.BaseResponse;

import java.util.List;
import java.util.UUID;

public interface DealerService {
    BaseResponse<DealerDto> create(DealerRequest request);
    BaseResponse<List<DealerDto>> findAll();
    BaseResponse<DealerDto> findById(UUID id);
    BaseResponse<DealerDto> update(UUID id, DealerRequest request);
}

