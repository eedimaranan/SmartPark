package com.isagani.smartpark.repo;

import com.isagani.smartpark.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;

public interface VehicleRepo extends JpaRepository<Vehicle,String> {
}
