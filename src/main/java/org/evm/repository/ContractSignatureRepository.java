package org.evm.repository;

import org.evm.domain.entity.ContractSignature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ContractSignatureRepository extends JpaRepository<ContractSignature, UUID> {
    List<ContractSignature> findByContractId(UUID contractId);
}
