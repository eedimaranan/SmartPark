package com.isagani.smartpark.repo;

import com.isagani.smartpark.entity.ParkingLot;
import com.isagani.smartpark.entity.ParkingRecord;
import com.isagani.smartpark.entity.Vehicle;
import com.isagani.smartpark.enums.ParkingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingRecordRepo extends JpaRepository<ParkingRecord,Long> {
    boolean existsByVehicleAndStatus(Vehicle vehicle, ParkingStatus status);
    Optional<ParkingRecord> findByVehicleAndStatus(Vehicle vehicle, ParkingStatus status);
    List<ParkingRecord> findByParkingLotAndStatus(ParkingLot parkingLot, ParkingStatus status);
    List<ParkingRecord> findByStatus(ParkingStatus parkingStatus);
}
