package org.evm.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = ("promotions"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Promotion extends BaseUUIDEntity {

    @Column(length = 100, nullable = false)
    private String title;

    @Column(length = 200)
    private String description;
    
    private BigDecimal discountPercentage;

    private LocalDateTime startDate;

    private LocalDateTime endDate;
}
