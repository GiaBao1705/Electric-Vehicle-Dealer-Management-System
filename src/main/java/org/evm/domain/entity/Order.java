package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.domain.constant.OrderStatus;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = ("orders"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order extends BaseUUIDEntity {
    //    @ManyToOne
//    @JoinColumn(name = "dealer_id")
//    private Dealer dealer;
    @ManyToOne
    @JoinColumn(name = ("staff_id"))
    private Staff staff;

    @ManyToOne
    @JoinColumn(name = ("customer_id"))
    private Customer customer;

    @Column(unique = true)
    private String orderNo;
    private BigDecimal totalPrice = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @Column(nullable = false)
    private LocalDateTime orderDate = LocalDateTime.now();

//    private LocalDateTime expectedDeliveryDate;

    //    @OneToOne
//    @JoinColumn(name = "quote_id")
//    private Quote quote;
}
