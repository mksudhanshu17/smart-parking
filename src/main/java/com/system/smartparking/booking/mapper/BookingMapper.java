package com.system.smartparking.booking.mapper;

import com.system.smartparking.booking.dto.BookingResponse;
import com.system.smartparking.booking.entity.Booking;
import com.system.smartparking.parkinglot.entity.ParkingLot;
import com.system.smartparking.parkingslot.entity.ParkingSlot;
import com.system.smartparking.user.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class BookingMapper {

    public Booking mapToBooking(User user, ParkingLot parkingLot, ParkingSlot parkingSlot,
                                LocalDateTime startTime, LocalDateTime endTime) {
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setParkingLot(parkingLot);
        booking.setParkingSlot(parkingSlot);
        booking.setStartTime(startTime);
        booking.setEndTime(endTime);
        return booking;
    }

    public BookingResponse mapToResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getUser() != null ? booking.getUser().getId() : null,
                booking.getParkingLot() != null ? booking.getParkingLot().getId() : null,
                booking.getParkingSlot() != null ? booking.getParkingSlot().getId() : null,
                booking.getStartTime(),
                booking.getEndTime(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );
    }
}
