package com.isagani.smartpark.service;

import com.isagani.smartpark.entity.Vehicle;
import com.isagani.smartpark.enums.VehicleType;
import com.isagani.smartpark.repo.VehicleRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class VehicleService {

    private VehicleRepo vehicleRepo;

    public VehicleService(VehicleRepo vehicleRepo) {
        this.vehicleRepo = vehicleRepo;
    }

    public void saveVehicle(String licensePlate, String ownerName, VehicleType vehicleType){
        log.info("start saveVehicle");
        try{
            if (vehicleRepo.existsById(licensePlate)) {
                log.info("Vehicle exists: {}", licensePlate);
                return;
            }
            Vehicle vehicle = new Vehicle();
            vehicle.setLicensePlate(licensePlate);
            vehicle.setVehicleType(vehicleType);
            vehicle.setOwnerName(ownerName);

            log.info("Vehicle added: licensePlate: {}, vehicleType: {}, ownerName: {}",
                    licensePlate,vehicleType,ownerName);

            vehicleRepo.save(vehicle);
            log.info("end saveVehicle");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
