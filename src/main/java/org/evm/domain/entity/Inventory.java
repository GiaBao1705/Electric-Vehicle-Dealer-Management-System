package org.evm.domain.entity;

import org.evm.lib.base.entity.BaseUUIDEntity;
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
    private int quantity = 0;

    private int minLevel;
    private int maxLevel;

    @ManyToOne
    @JoinColumn(name = ("dealer_id"))
    private Dealer dealer;

    @ManyToOne
    @JoinColumn(name = ("vehicle_id"))
    private Vehicle vehicles;

//    @ManyToOne
//    @JoinColumn(name = "vehicle_model_id")
//    private VehicleModel vehicles;
}
