package org.evm.domain.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.math.BigDecimal;

@Entity
@Table(name = ("order_items"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem extends BaseUUIDEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = ("order_id"))
    private Order order;

    @Column(nullable = false)
    private int qty;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    private BigDecimal discountAmount = BigDecimal.ZERO;
    //    @ManyToOne
//    @JoinColumn(name = "promotion_id")
//    private Promotion promotion;
    @Column(nullable = false)
    private BigDecimal lineTotal;
    @ManyToOne
    @JoinColumn(name = ("allocated_vehicle_id"))
    private Vehicle allocatedVehicle;
}