package com.isagani.smartpark.service;

import com.isagani.smartpark.dto.ParkedVehicleResponse;
import com.isagani.smartpark.dto.ParkingLotStatusResponse;
import com.isagani.smartpark.entity.ParkingLot;
import com.isagani.smartpark.entity.ParkingRecord;
import com.isagani.smartpark.entity.Vehicle;
import com.isagani.smartpark.enums.ParkingStatus;
import com.isagani.smartpark.enums.VehicleType;
import com.isagani.smartpark.repo.ParkingLotRepo;
import com.isagani.smartpark.repo.ParkingRecordRepo;
import com.isagani.smartpark.repo.VehicleRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class ParkingRecordService {

    private ParkingLotRepo parkingLotRepo;
    private VehicleRepo vehicleRepo;
    private ParkingRecordRepo parkingRecordRepo;


    public ParkingRecordService(ParkingLotRepo parkingLotRepo, VehicleRepo vehicleRepo, ParkingRecordRepo parkingRecordRepo) {
        this.parkingLotRepo = parkingLotRepo;
        this.vehicleRepo = vehicleRepo;
        this.parkingRecordRepo = parkingRecordRepo;
    }
    @Transactional
    public void checkIn(String licensePlate,String parkingLot){
        log.info("checkIn started");

        try {
            Vehicle vehicle = vehicleRepo.findById(licensePlate).orElseThrow(() -> new RuntimeException("Vehicle not found"));
            ParkingLot lot = parkingLotRepo.findById(parkingLot).orElseThrow(() -> new RuntimeException("ParkingLot not found"));
            boolean exists = parkingRecordRepo.existsByVehicleAndStatus(vehicle, ParkingStatus.ACTIVE);

            if(exists){
                throw new RuntimeException("The Vehicle is already parked!");
            }
            if (lot.getOccupiedSpaces() >= lot.getCapacity()) {
                throw new RuntimeException("Parking lot is full");
            }
            ParkingRecord parkingRecord = new ParkingRecord();
            parkingRecord.setParkingLot(lot);
            parkingRecord.setCheckInTime(LocalDateTime.now());
            parkingRecord.setStatus(ParkingStatus.ACTIVE);
            parkingRecord.setVehicle(vehicle);

            log.info("parkingRecord added: lot: {}, vehicle: {}", lot,vehicle);

            lot.setOccupiedSpaces(lot.getOccupiedSpaces()+1);

            parkingRecordRepo.save(parkingRecord);
            parkingLotRepo.save(lot);

            log.info("checkIn ended");

        }catch (Exception e) {
            log.warn("Unexpected error");
            throw new RuntimeException(e.getMessage());
        }
    }

    @Transactional
    public double checkOut(String licensePlate){
        log.info("checkOut started");

        Vehicle vehicle = vehicleRepo.findById(licensePlate).orElseThrow(() -> new RuntimeException("Vehicle not found"));
        ParkingRecord record = parkingRecordRepo
                .findByVehicleAndStatus(vehicle, ParkingStatus.ACTIVE)
                .orElseThrow(() -> new RuntimeException("Vehicle is not currently parked"));
        ParkingLot parkingLot= record.getParkingLot();

        double cpm =parkingLot.getCostPerMinute();
        log.info("CPM: {}",cpm);

        LocalDateTime checkInTime = record.getCheckInTime();
        LocalDateTime now = LocalDateTime.now();
        long between =ChronoUnit.MINUTES.between(checkInTime,now);
        log.info("between: {}",between);

        double cost = between * cpm;
        log.info("The costs of parking : {}",cost);

        record.setCheckOutTime(now);
        record.setStatus(ParkingStatus.CHECKED_OUT);

        parkingLot.setOccupiedSpaces(
                Math.max(0, parkingLot.getOccupiedSpaces() - 1)
        );

        parkingRecordRepo.save(record);
        parkingLotRepo.save(parkingLot);

        log.info("checkOut ended");
        return cost;

    }

    public ParkingLotStatusResponse occupancy(String lotId){
        log.info("occupancy started");
        ParkingLot lot = parkingLotRepo.findById(lotId).orElseThrow(() -> new RuntimeException("ParkingLot not found"));

        int available = Math.max(0, lot.getCapacity() - lot.getOccupiedSpaces());

        ParkingLotStatusResponse response = new ParkingLotStatusResponse();
        response.setCapacity(lot.getCapacity());
        response.setLotId(lot.getLotId());
        response.setAvailableSpaces(available);
        response.setOccupiedSpaces(lot.getOccupiedSpaces());

        log.info("occupancy ended");
        return response;

    }

    public List<ParkedVehicleResponse> parkedVehicles(String lotId){
        log.info("parkedVehicles started");
        ParkingLot lot = parkingLotRepo.findById(lotId).orElseThrow(() -> new RuntimeException("ParkingLot not found"));
        List<ParkingRecord> records = parkingRecordRepo.findByParkingLotAndStatus(lot,ParkingStatus.ACTIVE);

        List<ParkedVehicleResponse> result = new ArrayList<>();

       for(ParkingRecord r: records){
           Vehicle vehicle = r.getVehicle();

           ParkedVehicleResponse response = new ParkedVehicleResponse();
           response.setLicensePlate(vehicle.getLicensePlate());
           response.setOwnerName(vehicle.getOwnerName());

           result.add(response);
       }
        log.info("parkedVehicles ended");
       return result;
    }
}
