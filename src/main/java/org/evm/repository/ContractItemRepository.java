package org.evm.repository;

import org.evm.domain.entity.ContractItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ContractItemRepository extends JpaRepository<ContractItem, UUID> {
    List<ContractItem> findByContractId(UUID contractId);
}
