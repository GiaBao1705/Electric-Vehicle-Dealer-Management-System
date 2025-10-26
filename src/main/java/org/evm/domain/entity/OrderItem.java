package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = ("order_items"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem extends BaseUUIDEntity {
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = ("order_id"))
    private Order order;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private int reservedQty;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private BigDecimal lineTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("model_id"))
    private VehicleModel model;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("vehicle_id"))
    private Vehicle vehicle;

    private BigDecimal discountAmount;
    // @ManyToOne
    // @JoinColumn(name = "promotion_id")
    // private Promotion promotion;

}