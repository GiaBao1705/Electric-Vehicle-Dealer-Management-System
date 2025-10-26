package org.evm.repository;

import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.dto.response.VehicleResponse2;
import org.evm.domain.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {
    boolean existsByVin(String vin);
    List<Vehicle> findByCurrentDealer_IdAndStatus(UUID dealerId, VehicleStatus status);

    @Query("SELECT new org.evm.domain.dto.response.VehicleResponse2(" +
            "v.model.id, v.model.name, v.color, v.version, COUNT(v)) " +
            "FROM Vehicle v " +
            "WHERE v.model.id = :modelId " +
            "GROUP BY v.model.id, v.model.name, v.color, v.version")
    List<VehicleResponse2> getVehicleByModelId(@Param("modelId") UUID modelId);
}
