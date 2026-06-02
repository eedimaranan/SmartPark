package com.isagani.smartpark.entity;

import com.isagani.smartpark.enums.VehicleType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Vehicle {

    @Id
    private String licensePlate;

    private String ownerName;

    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
}
