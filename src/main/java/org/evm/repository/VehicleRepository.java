package org.evm.repository;

import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.constant.VehicleVersion;
import org.evm.domain.dto.response.VehicleResponse2;
import org.evm.domain.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;
import java.util.UUID;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID>, JpaSpecificationExecutor<Vehicle> {
    boolean existsByVin(String vin);

    List<Vehicle> findByCurrentDealer_IdAndStatus(UUID dealerId, VehicleStatus status);

    // Cách 1: Method naming convention - Simple và dễ đọc
    List<Vehicle> findByModel_IdAndStatus(UUID modelId, VehicleStatus status);

    // Cách 2: JPQL Query - Performance tốt hơn vì group by ở DB
    @Query("SELECT new org.evm.domain.dto.response.VehicleResponse2(" +
            "v.model.id, v.model.name, v.color, v.version, COUNT(v)) " +
            "FROM Vehicle v " +
            "WHERE v.model.id = :modelId AND v.status = :status " +
            "GROUP BY v.model.id, v.model.name, v.color, v.version")
    List<VehicleResponse2> getVehicleCountsByModelIdAndStatus(@Param("modelId") UUID modelId,
            @Param("status") VehicleStatus status);

    long countByModel_IdAndColorAndVersion(UUID modelId, VehicleColor color, VehicleVersion version);

    @Query("""
            SELECT v.status, COUNT(v)
            FROM Vehicle v
            WHERE v.currentDealer.id = :dealerId
            GROUP BY v.status
            """)
    List<Object[]> countByStatusAtDealer(@Param("dealerId") UUID dealerId);

    @Query("""
            SELECT v
            FROM Vehicle v
            WHERE v.currentDealer.id = :dealerId
              AND (:status IS NULL OR v.status = :status)
              AND (
                    :q IS NULL
                 OR lower(v.vin)  LIKE lower(concat('%', :q, '%'))
                 OR lower(v.code) LIKE lower(concat('%', :q, '%'))
              )
            """)
    Page<Vehicle> searchAtDealer(@Param("dealerId") UUID dealerId,
                                 @Param("status") VehicleStatus status,
                                 @Param("q") String q,
                                 Pageable pageable);
}
