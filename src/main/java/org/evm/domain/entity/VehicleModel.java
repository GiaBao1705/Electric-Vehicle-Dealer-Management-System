package org.evm.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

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
    private Integer year;
    private Integer horsepower;
    private BigDecimal basePrice; // Base price for this model

    // private String type; // e.g., Sedan, SUV, Truck
    // private String image_url; // URL to an image of the vehicle
    // private String transmission; // e.g., Automatic, Manual
    // private double engine_size; // in liters
    // private Integer torque; // in lb-ft
    // private double fuel_efficiency; // in MPG or MPGe
    // private String features; // e.g., Sunroof, Navigation, Bluetooth
    // private String safety_ratings; // e.g., NHTSA or IIHS ratings
    private Integer rangeKm; // Quãng đường 1 lần sạc
    private Double batteryCapacity; // Dung lượng pin
    private String description; // Mô tả chi tiết

    @OneToMany(mappedBy = "model", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Vehicle> vehicles = new ArrayList<>();

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = ("manufacturer_id"), nullable = false)
    private Manufacturer manufacturer;

    @Column(name = "image_url")
    private String imageUrl;

}