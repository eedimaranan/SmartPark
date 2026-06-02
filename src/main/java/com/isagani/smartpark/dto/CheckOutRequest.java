package com.isagani.smartpark.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CheckOutRequest {
    @NotBlank(message = "License plate is required")
    @NotNull
    private String licensePlate;
}
