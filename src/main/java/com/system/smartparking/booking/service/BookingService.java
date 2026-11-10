package com.system.smartparking.booking.service;

import com.system.smartparking.booking.dto.BookingResponse;
import com.system.smartparking.booking.dto.CreateBookingRequest;
import com.system.smartparking.user.entity.User;

import java.util.List;

public interface BookingService {
    BookingResponse createBooking(CreateBookingRequest request, User user);

    BookingResponse getBookingById(Long id);

    List<BookingResponse> getAllBookings();

    void deleteBooking(Long id);
}
