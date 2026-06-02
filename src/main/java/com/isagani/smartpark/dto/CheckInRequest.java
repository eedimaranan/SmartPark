package com.isagani.smartpark.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CheckInRequest {
    @NotBlank(message = "License plate is required")
    @NotNull
    String licensePlate;

    @NotNull
    @NotBlank(message = "parkingLot is required")
    String parkingLot;
}
