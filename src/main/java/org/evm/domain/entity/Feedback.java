package org.evm.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.lib.base.entity.BaseUUIDEntity;

@Entity
@Table(name = ("feedbacks"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Feedback extends BaseUUIDEntity {

    private String subject;
    private String message;

    private int rating; // 1 to 5
    private String comment;
    // customer id
    // order id
    // vehicle id
}
