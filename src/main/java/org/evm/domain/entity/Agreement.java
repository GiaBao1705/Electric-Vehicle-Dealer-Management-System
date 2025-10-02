package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.time.LocalDate;

@Entity
@Table(name = ("agreements"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agreement extends BaseUUIDEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("customer_id"), nullable = false)
    private Customer customer;
    private LocalDate agreementDate;
    private String termsAndConditions;
    private String status; // active, expired, terminated
}
