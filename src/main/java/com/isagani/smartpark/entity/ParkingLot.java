package com.isagani.smartpark.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "parking_lot")
public class ParkingLot {

    @Id
    private String lotId;

    private String location;

    private int capacity;

    private int occupiedSpaces;

    private double costPerMinute;
}
