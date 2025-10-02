package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.domain.constant.PaymentMethod;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = ("payments"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment extends BaseUUIDEntity {

    @Column(nullable = false)
    private LocalDateTime payDate = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;

    @Column(nullable = false)
    private BigDecimal amount;

    private String refNo;

    private String status;

    @ManyToOne
    @JoinColumn(name = ("received_by"))
    private Account receivedBy;

//    @ManyToOne
//    @JoinColumn(name = ("customer_id"))
//    private Customer customer;
}