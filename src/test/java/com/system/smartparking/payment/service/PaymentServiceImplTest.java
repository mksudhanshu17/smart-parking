package com.system.smartparking.payment.service;

import com.system.smartparking.booking.entity.Booking;
import com.system.smartparking.booking.entity.BookingStatus;
import com.system.smartparking.booking.repository.BookingRepository;
import com.system.smartparking.exception.ResourceAlreadyExistsException;
import com.system.smartparking.payment.dto.PaymentResponse;
import com.system.smartparking.payment.dto.ProcessPaymentRequest;
import com.system.smartparking.payment.entity.Payment;
import com.system.smartparking.payment.entity.PaymentMethod;
import com.system.smartparking.payment.entity.PaymentStatus;
import com.system.smartparking.payment.repository.PaymentRepository;
import com.system.smartparking.parkingslot.entity.ParkingSlot;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PaymentServiceImplTest {
    private PaymentRepository paymentRepository;
    private BookingRepository bookingRepository;
    private PaymentServiceImpl paymentService;
    private Booking booking;

    @BeforeEach
    void setUp() {
        paymentRepository = mock(PaymentRepository.class);
        bookingRepository = mock(BookingRepository.class);
        paymentService = new PaymentServiceImpl(paymentRepository, bookingRepository);

        ParkingSlot parkingSlot = new ParkingSlot();
        parkingSlot.setPerHourPrice(new BigDecimal("7.50"));

        booking = new Booking();
        booking.setId(1L);
        booking.setStatus(BookingStatus.PENDING);
        booking.setStartTime(LocalDateTime.of(2026, 1, 1, 10, 0));
        booking.setEndTime(LocalDateTime.of(2026, 1, 1, 12, 0));
        booking.setParkingSlot(parkingSlot);

        when(bookingRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(booking));
        when(paymentRepository.existsByBookingIdAndPaymentStatus(1L, PaymentStatus.SUCCESS)).thenReturn(false);
        when(paymentRepository.save(any(Payment.class))).thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void successfulPaymentCalculatesAmountAndConfirmsBooking() {
        ProcessPaymentRequest request = new ProcessPaymentRequest();
        request.setBookingId(1L);
        request.setPaymentMethod(PaymentMethod.UPI);

        PaymentResponse response = paymentService.processPayment(request);

        assertEquals(new BigDecimal("15.00"), response.getAmount());
        assertEquals(PaymentStatus.SUCCESS, response.getPaymentStatus());
        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
        verify(paymentRepository).save(any(Payment.class));
    }

    @Test
    void failedPaymentDoesNotConfirmBooking() {
        ProcessPaymentRequest request = new ProcessPaymentRequest();
        request.setBookingId(1L);
        request.setPaymentMethod(PaymentMethod.CARD);
        request.setPaymentStatus(PaymentStatus.FAILED);

        PaymentResponse response = paymentService.processPayment(request);

        assertEquals(PaymentStatus.FAILED, response.getPaymentStatus());
        assertEquals(BookingStatus.PENDING, booking.getStatus());
    }

    @Test
    void successfulPaymentCannotBeRepeated() {
        when(paymentRepository.existsByBookingIdAndPaymentStatus(1L, PaymentStatus.SUCCESS)).thenReturn(true);
        ProcessPaymentRequest request = new ProcessPaymentRequest();
        request.setBookingId(1L);
        request.setPaymentMethod(PaymentMethod.CASH);

        assertThrows(ResourceAlreadyExistsException.class, () -> paymentService.processPayment(request));
        verify(paymentRepository, never()).save(any(Payment.class));
    }
}
