package com.system.smartparking.payment.repository;

import com.system.smartparking.payment.entity.Payment;
import com.system.smartparking.payment.entity.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    boolean existsByBookingIdAndPaymentStatus(Long bookingId, PaymentStatus paymentStatus);
}
