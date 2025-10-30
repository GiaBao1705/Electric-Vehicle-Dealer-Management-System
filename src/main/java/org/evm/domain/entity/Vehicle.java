package org.evm.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.constant.VehicleVersion;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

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

    private OffsetDateTime mfgDate; // manufacturing date

    private BigDecimal batteryKwh; // battery_capacity

    @Enumerated(EnumType.STRING)
    private VehicleVersion version; // Eco, Plus, Premium

    private Integer rangeKm; // range_per_charge

    private Integer seat; // seating_capacity

    private Integer baseWarrantyMonths;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private VehicleColor color;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;

    @ManyToOne
    @JoinColumn(name = ("current_dealer_id"))
    private Dealer currentDealer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("model_id"), nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "manufacturer"})
    private VehicleModel model;

    @Column(name = "image_url")
    private String imageUrl;

    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "manufacturer_id", nullable = false)
    // @JsonIgnoreProperties({"hibernateLazyInitializer", "handler",
    // "vehicleModels"})
    // private Manufacturer manufacturer;
}
