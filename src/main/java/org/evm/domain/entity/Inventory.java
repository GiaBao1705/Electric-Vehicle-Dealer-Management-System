package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = ("inventories"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventory extends BaseUUIDEntity {

    private String name;

    @Column(nullable = false)
    private int qtyOnHand;

    @Column(nullable = false)
    private int qtyReserved;

    @Column(nullable = false)
    private int qtyIncoming;

    @Column(nullable = false)
    private int quantity;

    public int available() {
        return qtyOnHand - qtyReserved;
    }

    @ManyToOne
    @JoinColumn(name = ("model_id"))
    private VehicleModel models;

    @ManyToOne
    @JoinColumn(name = "dealer_id", nullable = true)
    private Dealer dealer;
}
