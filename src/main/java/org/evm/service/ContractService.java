package org.evm.service;

import java.util.List;
import java.util.UUID;
import org.evm.domain.dto.request.CreateContractRequest;
import org.evm.domain.dto.request.SignContractRequest;
import org.evm.domain.dto.response.ContractResponse;
import org.evm.domain.entity.Contract;

public interface ContractService {
    ContractResponse createContract(CreateContractRequest request);
    ContractResponse getContract(UUID id);
    ContractResponse signContract(SignContractRequest request);
    ContractResponse cancelContract(UUID id, String reason);
    String generateContractPdf(UUID id);
    List<ContractResponse> getAllContracts();
}