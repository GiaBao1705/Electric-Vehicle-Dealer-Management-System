package org.evm.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = ("vehicle_models"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class VehicleModel extends BaseUUIDEntity {
    private String name;
    private int year;
    private int horsepower;

//    private String type; // e.g., Sedan, SUV, Truck
//    private String image_url; // URL to an image of the vehicle
//    private String transmission; // e.g., Automatic, Manual
//    private double engine_size; // in liters
//    private int torque; // in lb-ft
//    private double fuel_efficiency; // in MPG or MPGe
//    private String features; // e.g., Sunroof, Navigation, Bluetooth
//    private String safety_ratings; // e.g., NHTSA or IIHS ratings
    private String version;        // Eco, Plus, Premium
    private Integer rangeKm;       // Quãng đường 1 lần sạc
    private Double batteryCapacity; // Dung lượng pin
    private String description;    // Mô tả chi tiết

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = ("manufacturer_id"), nullable = false)
    private Manufacturer manufacturer;
}