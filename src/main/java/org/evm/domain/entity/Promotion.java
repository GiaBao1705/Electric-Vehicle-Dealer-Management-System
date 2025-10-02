package org.evm.domain.entity;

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

    private String title;

    private String description;
    
    private BigDecimal discountPercentage;

    private LocalDateTime startDate;

    private LocalDateTime endDate;
}
