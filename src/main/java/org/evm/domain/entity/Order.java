package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.evm.domain.constant.OrderStatus;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = ("orders"))
@Getter
@Setter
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
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(nullable = false)
    private LocalDateTime orderDate;

//    private LocalDateTime expectedDeliveryDate;

    //    @OneToOne
//    @JoinColumn(name = "quote_id")
//    private Quote quote;
}
