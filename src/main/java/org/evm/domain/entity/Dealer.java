package org.evm.domain.entity;

import org.evm.lib.base.entity.BaseUUIDEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "dealers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dealer extends BaseUUIDEntity {

    @Column(name = "dealer_name")
    private String dealerName;
    @Column(name = "address")
    private String address;

    @OneToMany(mappedBy = "dealer")
    private List<Staff> staffs;

    @OneToMany(mappedBy = "dealer")
    private List<Inventory> inventories;
}
