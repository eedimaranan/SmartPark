package com.isagani.smartpark.controller;

import com.isagani.smartpark.dto.CheckInRequest;
import com.isagani.smartpark.dto.ParkingRequest;
import com.isagani.smartpark.dto.VehicleRequest;
import com.isagani.smartpark.service.ParkingRecordService;
import com.isagani.smartpark.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {
    private VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody VehicleRequest request){
        vehicleService.saveVehicle(request.getLicensePlate(), request.getOwnerName(), request.getVehicleType()) ;
    return ResponseEntity.ok("Vehicle Registered");
    }
}
