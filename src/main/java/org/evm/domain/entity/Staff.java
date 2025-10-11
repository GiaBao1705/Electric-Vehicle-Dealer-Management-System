package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = ("staffs"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Staff extends BaseUUIDEntity {

    @Column(nullable = false)
    private String fullName;

    @ManyToOne
    @JoinColumn(name = ("dealer_id"))
    private Dealer dealer;

    @OneToOne
    @JoinColumn(name = ("account_id"), referencedColumnName = ("id"))
    private Account account;
}
