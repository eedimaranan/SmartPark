package com.isagani.smartpark.controller;

import com.isagani.smartpark.dto.*;
import com.isagani.smartpark.service.ParkingLotService;
import com.isagani.smartpark.service.ParkingRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking")
public class ParkingController {
    private ParkingRecordService parkingRecordService;
    private ParkingLotService parkingLotService;

    public ParkingController(ParkingRecordService parkingRecordService, ParkingLotService parkingLotService) {
        this.parkingRecordService = parkingRecordService;
        this.parkingLotService = parkingLotService;
    }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody ParkingRequest request){
        parkingLotService.saveParkingLot(request.getLotId(),request.getLocation(),request.getCapacity(),request.getOccupiedSpaces(),request.getCostPerMinute());
        return ResponseEntity.ok("Park Registered");
    }

    @PostMapping("/checkin")
    public ResponseEntity<String> checkIn(@RequestBody CheckInRequest request){
        parkingRecordService.checkIn(request.getLicensePlate(), request.getParkingLot());

        return ResponseEntity.ok("Vehicle checked in!");
    }
    @PostMapping("/checkout")
    public ResponseEntity<String> checkIn(@RequestBody CheckOutRequest request){
        parkingRecordService.checkOut(request.getLicensePlate());

        return ResponseEntity.ok("Vehicle checked out!");
    }
    @GetMapping("/{lotId}/status")
    public ParkingLotStatusResponse occupancy(@PathVariable String lotId){
        return parkingRecordService.occupancy(lotId);
    }
    @GetMapping("/{lotId}/vehicles")
    public List<ParkedVehicleResponse> vehicle(@PathVariable String lotId){
        return parkingRecordService.parkedVehicles(lotId);
    }
}
