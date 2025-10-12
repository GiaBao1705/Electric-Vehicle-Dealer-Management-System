package org.evm.repository;

import org.evm.domain.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, UUID> {
    List<Inventory> findByDealerId(UUID dealerId);

    Optional<Inventory> findByDealerIdAndVehiclesId(UUID dealerId, UUID vehicleId);

    List<Inventory> findByVehiclesId(UUID vehicleId);
}
