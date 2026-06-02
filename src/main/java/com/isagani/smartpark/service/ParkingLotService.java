package com.isagani.smartpark.service;

import com.isagani.smartpark.entity.ParkingLot;
import com.isagani.smartpark.repo.ParkingLotRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ParkingLotService {

    private ParkingLotRepo parkingLotRepo;

    public ParkingLotService(ParkingLotRepo parkingLotRepo) {
        this.parkingLotRepo = parkingLotRepo;
    }

    public void saveParkingLot(String lotId,String location,int capacity,int occupiedSpaces,double costPerMinute){
        log.info("start saveParkingLot");
        try{
            if(parkingLotRepo.existsById(lotId)){
            log.info("Parking exists: {}", lotId);
            return;
        }

            ParkingLot parkingLot = new ParkingLot();
            parkingLot.setOccupiedSpaces(occupiedSpaces);
            parkingLot.setLocation(location);
            parkingLot.setCapacity(capacity);
            parkingLot.setCostPerMinute(costPerMinute);
            parkingLot.setLotId(lotId);

            log.info("Parking added: lotId: {}, location: {}, capacity: {}, costPerMinute: {}", lotId,location,capacity,costPerMinute);

            parkingLotRepo.save(parkingLot);
            log.info("end saveParkingLot");}

        catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}
