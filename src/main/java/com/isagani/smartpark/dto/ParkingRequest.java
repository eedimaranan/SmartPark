package com.isagani.smartpark.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ParkingRequest {
    @NotBlank(message = "lotId is required")
    @NotNull
    @Size(max = 50, message = "Lot ID must be at most 50 characters")
    private String lotId;

    @NotBlank(message = "location is required")
    @NotNull
    private String location;

    @NotBlank(message = "capacity is required")
    @NotNull
    private int capacity;

    @NotBlank(message = "occupiedSpaces is required")
    @NotNull
    private int occupiedSpaces;

    @NotBlank(message = "costPerMinute is required")
    @NotNull
    private double costPerMinute;
}
