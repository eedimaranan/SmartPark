package com.isagani.smartpark.dto;

import lombok.Data;

@Data
public class ParkedVehicleResponse {
    private String licensePlate;
    private String ownerName;
}
