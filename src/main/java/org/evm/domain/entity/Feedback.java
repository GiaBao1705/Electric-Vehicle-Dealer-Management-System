package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.evm.lib.base.entity.BaseUUIDEntity;

@Entity
@Table(name = ("feedbacks"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Feedback extends BaseUUIDEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("customer_id"), nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("order_id"), nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("vehicle_id"), nullable = false)
    private Vehicle vehicle;

    private String subject;
    private String message;

    private int rating; // 1 to 5
    private String comment;
}
