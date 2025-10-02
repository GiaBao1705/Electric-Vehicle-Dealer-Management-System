package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.evm.lib.base.entity.BaseUUIDEntity;

@Entity
@Table(name = ("vehicle_models"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleModel extends BaseUUIDEntity {
    private String name;
    private int year;

//    private String image_url; // URL to an image of the vehicle
//    private String type; // e.g., Sedan, SUV, Truck
//    private String transmission; // e.g., Automatic, Manual
//    private double engine_size; // in liters
//    private int horsepower;
//    private int torque; // in lb-ft
//    private double fuel_efficiency; // in MPG or MPGe
//    private String features; // e.g., Sunroof, Navigation, Bluetooth
//    private String safety_ratings; // e.g., NHTSA or IIHS ratings

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = ("manufacturer_id"), nullable = false)
    private Manufacturer manufacturer;
}