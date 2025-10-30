package org.evm.repository;

import org.evm.domain.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, UUID> {

    List<Inventory> findByModelsId(UUID modelId);

    @Query("""
    SELECT COALESCE(SUM(i.quantity), 0)
    FROM Inventory i
    WHERE i.models.id = :modelId
""")
    Long findQuantityByModelId(@Param("modelId") UUID modelId);

    Optional<Inventory> findByDealerId(UUID dealerId);

}
