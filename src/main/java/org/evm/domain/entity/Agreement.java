package org.evm.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.time.LocalDate;

@Entity
@Table(name = ("agreements"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agreement extends BaseUUIDEntity {
    //customer id
    private LocalDate agreementDate;
    private String termsAndConditions;
    private String status; // active, expired, terminated
}
