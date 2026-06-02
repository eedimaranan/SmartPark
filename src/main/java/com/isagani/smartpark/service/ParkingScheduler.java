package com.isagani.smartpark.service;

import com.isagani.smartpark.entity.ParkingLot;
import com.isagani.smartpark.entity.ParkingRecord;
import com.isagani.smartpark.enums.ParkingStatus;
import com.isagani.smartpark.repo.ParkingLotRepo;
import com.isagani.smartpark.repo.ParkingRecordRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Slf4j
public class ParkingScheduler {
    private ParkingRecordRepo parkingRecordRepo;
    private ParkingLotRepo parkingLotRepo;

    public ParkingScheduler(ParkingRecordRepo parkingRecordRepo, ParkingLotRepo parkingLotRepo) {
        this.parkingRecordRepo = parkingRecordRepo;
        this.parkingLotRepo = parkingLotRepo;
    }

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void scheduler() {
        log.info("start scheduler");

        List<ParkingRecord> parkingRecords =
                parkingRecordRepo.findByStatus(ParkingStatus.ACTIVE);

        log.info("Active parkingRecords :{}",parkingRecords);

        LocalDateTime now = LocalDateTime.now();

        for (ParkingRecord record : parkingRecords) {

            long minutes = ChronoUnit.MINUTES.between(
                    record.getCheckInTime(),
                    now
            );

            if (minutes > 15) {

                record.setStatus(ParkingStatus.CHECKED_OUT);
                record.setCheckOutTime(now);
                log.info("CHECKED_OUT parkingRecords :{}",record);

                ParkingLot lot = record.getParkingLot();
                lot.setOccupiedSpaces(lot.getOccupiedSpaces() - 1);

                parkingLotRepo.save(lot);
            }
        }

        parkingRecordRepo.saveAll(parkingRecords);

        log.info("end scheduler");
    }
}
