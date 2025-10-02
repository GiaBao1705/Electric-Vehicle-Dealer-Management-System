package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = ("vehicles"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle extends BaseUUIDEntity {

    @Column(unique = true, nullable = false, length = 40)
    private String vin;

    @Column(nullable = false, length = 50)
    private String code;

    private OffsetDateTime mfgDate;

    private BigDecimal price;

    private BigDecimal batteryKwh; //battery_capacity

    private int rangeKm; //range_per_charge

    private int seat; //seating_capacity

    private int baseWarrantyMonths;

    @Column(length = 50)
    private String color;
//    private String status; // e.g., Available, Sold, Reserved

//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private VehicleStatus status = VehicleStatus.IN_FACTORY;

    @OneToMany(mappedBy = "vehicles", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<Inventory> inventories = new HashSet<>();

    //    @ManyToOne
//    @JoinColumn(name = "current_dealer_id")
//    private Dealer currentDealer;
}
