package org.evm.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.evm.domain.constant.VehicleStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = ("vehicles"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Vehicle extends BaseUUIDEntity {

    @Column(unique = true, nullable = false, length = 40)
    private String vin;

    @Column(nullable = false, length = 50)
    private String code;

    private OffsetDateTime mfgDate;  // manufacturing date

    private BigDecimal price;

    private BigDecimal batteryKwh; //battery_capacity

    private int rangeKm; //range_per_charge

    private int seat; //seating_capacity

    private int baseWarrantyMonths;

    @Column(length = 50)
    private String color;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;

    @OneToMany(mappedBy = "vehicles", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<Inventory> inventories = new HashSet<>();

        @ManyToOne
    @JoinColumn(name = "current_dealer_id")
    private Dealer currentDealer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "manufacturer"})
    private VehicleModel model;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "manufacturer_id", nullable = false)
//    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "vehicleModels"})
//    private Manufacturer manufacturer;
}
