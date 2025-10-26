package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.evm.domain.constant.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = ("orders"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order extends BaseUUIDEntity {
    @ManyToOne
    @JoinColumn(name = ("dealer_id"))
    private Dealer dealer;

    @ManyToOne
    @JoinColumn(name = ("staff_id"))
    private Staff staff;

    @ManyToOne
    @JoinColumn(name = ("customer_id"))
    private Customer customer;

    @Column(nullable = false, unique = true, length = 36)
    private String code; // public-facing order code (UUID short)

    @Column(unique = true)
    private String orderNo;
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(nullable = false)
    private LocalDateTime orderDate;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    // private LocalDateTime expectedDeliveryDate;

    // @OneToOne
    // @JoinColumn(name = "quote_id")
    // private Quote quote;
}
