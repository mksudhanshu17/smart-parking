package com.system.smartparking.booking.service;

import com.system.smartparking.booking.dto.BookingResponse;
import com.system.smartparking.booking.dto.CreateBookingRequest;
import com.system.smartparking.booking.entity.Booking;
import com.system.smartparking.booking.mapper.BookingMapper;
import com.system.smartparking.booking.repository.BookingRepository;
import com.system.smartparking.exception.ResourceAlreadyExistsException;
import com.system.smartparking.exception.ResourceNotFoundException;
import com.system.smartparking.parkinglot.entity.ParkingLot;
import com.system.smartparking.parkinglot.repository.ParkingLotRepository;
import com.system.smartparking.parkingslot.entity.ParkingSlot;
import com.system.smartparking.parkingslot.entity.SlotStatus;
import com.system.smartparking.parkingslot.repository.ParkingSlotRepository;
import com.system.smartparking.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final ParkingSlotRepository parkingSlotRepository;
    private final BookingMapper bookingMapper;

    @Override
    @Transactional
    public BookingResponse createBooking(CreateBookingRequest request, User user) {
        if (request == null || user == null) {
            throw new ResourceNotFoundException("Booking details and user are required");
        }

        LocalDateTime startTime = request.getStartTime();
        LocalDateTime endTime = request.getEndTime();

        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("End time must be after start time");
        }

        ParkingLot parkingLot = parkingLotRepository.findById(request.getParkingLotId())
                .orElseThrow(() -> new ResourceNotFoundException("Parking Lot Not Found"));

        ParkingSlot parkingSlot = parkingSlotRepository.findById(request.getParkingSlotId())
                .orElseThrow(() -> new ResourceNotFoundException("Parking Slot Not Found"));

        if (!parkingSlot.getParkingLot().getId().equals(parkingLot.getId())) {
            throw new ResourceNotFoundException("Parking Slot does not belong to this Parking Lot");
        }

        if (parkingSlot.getSlotStatus() != SlotStatus.AVAILABLE) {
            throw new ResourceAlreadyExistsException("Parking slot is not available for the selected time");
        }

        if (bookingRepository.existsByParkingSlotIdAndStartTimeLessThanAndEndTimeGreaterThan(
                request.getParkingSlotId(), startTime, endTime)) {
            throw new ResourceAlreadyExistsException("Slot not empty");
        }

        Booking booking = bookingMapper.mapToBooking(user, parkingLot, parkingSlot, startTime, endTime);
        parkingSlot.setSlotStatus(SlotStatus.RESERVED);
        bookingRepository.saveAndFlush(booking);

        return bookingMapper.mapToResponse(booking);
    }

    @Override
    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        return bookingMapper.mapToResponse(booking);
    }

    @Override
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(bookingMapper::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        ParkingSlot parkingSlot = booking.getParkingSlot();
        if (parkingSlot != null) {
            parkingSlot.setSlotStatus(SlotStatus.AVAILABLE);
        }

        bookingRepository.delete(booking);
    }
}
