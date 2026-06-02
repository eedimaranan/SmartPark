package com.isagani.smartpark.dto;

import com.isagani.smartpark.enums.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VehicleRequest {

    @NotBlank(message = "License plate is required")
    @NotNull
    private String licensePlate;

    @NotBlank(message = "Owner name is required")
    @NotNull
    private String ownerName;

    @NotBlank(message = "vehicleType is required")
    @NotNull
    private VehicleType vehicleType;
}
