package com.isagani.smartpark.repo;

import com.isagani.smartpark.entity.ParkingLot;
import com.isagani.smartpark.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingLotRepo extends JpaRepository<ParkingLot,String> {
}
