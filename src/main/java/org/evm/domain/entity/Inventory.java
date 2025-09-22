package org.evm.domain.entity;

import org.evm.lib.base.entity.BaseUUIDEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "inventories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventory extends BaseUUIDEntity {

    private String name;

    @ManyToOne
    @JoinColumn(name = "dealer_id")
    private Dealer dealer;

    @OneToMany(mappedBy = "inventory", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Vehicle> vehicles = new ArrayList<>();
    //      ^
    // init empty list to avoid null pointer exception
    // add new with business method
}
