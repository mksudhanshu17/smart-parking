package com.system.smartparking.payment.service;

import com.system.smartparking.booking.entity.Booking;
import com.system.smartparking.booking.entity.BookingStatus;
import com.system.smartparking.booking.repository.BookingRepository;
import com.system.smartparking.exception.ResourceAlreadyExistsException;
import com.system.smartparking.exception.ResourceNotFoundException;
import com.system.smartparking.payment.dto.PaymentResponse;
import com.system.smartparking.payment.dto.ProcessPaymentRequest;
import com.system.smartparking.payment.entity.Payment;
import com.system.smartparking.payment.entity.PaymentStatus;
import com.system.smartparking.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    @Override
    @Transactional
    public PaymentResponse processPayment(ProcessPaymentRequest request) {
        Booking booking = bookingRepository.findByIdForUpdate(request.getBookingId())
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (paymentRepository.existsByBookingIdAndPaymentStatus(booking.getId(), PaymentStatus.SUCCESS)) {
            throw new ResourceAlreadyExistsException("A successful payment already exists for this booking");
        }
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new IllegalArgumentException("Only pending bookings can be paid");
        }

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(calculateAmount(booking));
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentStatus(request.getPaymentStatus());
        payment.setTransactionId(UUID.randomUUID().toString());

        if (payment.getPaymentStatus() == PaymentStatus.SUCCESS) {
            booking.setStatus(BookingStatus.CONFIRMED);
        }

        return toResponse(paymentRepository.save(payment));
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));
        return toResponse(payment);
    }

    private BigDecimal calculateAmount(Booking booking) {
        Duration duration = Duration.between(booking.getStartTime(), booking.getEndTime());
        BigDecimal durationSeconds = BigDecimal.valueOf(duration.getSeconds())
                .add(BigDecimal.valueOf(duration.getNano(), 9));
        BigDecimal durationHours = durationSeconds.divide(BigDecimal.valueOf(3600), 12, RoundingMode.HALF_UP);

        return booking.getParkingSlot().getPerHourPrice()
                .multiply(durationHours)
                .setScale(2, RoundingMode.HALF_UP);
    }

    private PaymentResponse toResponse(Payment payment) {
        PaymentResponse response = new PaymentResponse();
        response.setId(payment.getId());
        response.setBookingId(payment.getBooking().getId());
        response.setAmount(payment.getAmount());
        response.setPaymentStatus(payment.getPaymentStatus());
        response.setPaymentMethod(payment.getPaymentMethod());
        response.setTransactionId(payment.getTransactionId());
        response.setCreatedAt(payment.getCreatedAt());
        return response;
    }
}
