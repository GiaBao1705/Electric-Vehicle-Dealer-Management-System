package org.evm.repository;

import org.evm.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findByDealerId(UUID dealerId);

    Optional<Order> findByOrderNo(String orderNo);

    List<Order> findByStaffId(UUID staffId);
}
