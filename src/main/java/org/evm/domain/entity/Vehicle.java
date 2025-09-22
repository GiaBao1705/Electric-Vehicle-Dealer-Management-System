package org.evm.domain.entity;

import lombok.*;
import org.evm.lib.base.entity.BaseUUIDEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle extends BaseUUIDEntity {
    private String make;
    private String model;
    private int year;
    private String vin; // Vehicle Identification Number
    private String color;
    private String type; // e.g., Sedan, SUV, Truck
    private double price;
    private String status; // e.g., Available, Sold, Reserved

    @ManyToOne
    @JoinColumn(name = "inventory_id")
    private Inventory inventory;
}