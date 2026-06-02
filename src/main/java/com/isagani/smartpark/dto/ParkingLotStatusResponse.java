package com.isagani.smartpark.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ParkingLotStatusResponse {
    private String lotId;
    private int capacity;
    private int occupiedSpaces;
    private int availableSpaces;
}
