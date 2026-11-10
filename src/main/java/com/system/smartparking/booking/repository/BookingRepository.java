package com.system.smartparking.booking.repository;

import com.system.smartparking.booking.entity.Booking;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
        boolean existsByParkingSlotIdAndStartTimeLessThanAndEndTimeGreaterThan(Long id, LocalDateTime startTime, LocalDateTime endTime);

        @Lock(LockModeType.PESSIMISTIC_WRITE)
        @Query("select b from Booking b where b.id = :id")
        Optional<Booking> findByIdForUpdate(@Param("id") Long id);
}
