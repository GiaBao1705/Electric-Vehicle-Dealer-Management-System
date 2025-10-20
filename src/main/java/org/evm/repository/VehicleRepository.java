package org.evm.repository;

import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {
    boolean existsByVin(String vin);
    List<Vehicle> findByCurrentDealer_IdAndStatus(UUID dealerId, VehicleStatus status);

}
