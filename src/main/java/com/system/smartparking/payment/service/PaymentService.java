package com.system.smartparking.payment.service;

import com.system.smartparking.payment.dto.PaymentResponse;
import com.system.smartparking.payment.dto.ProcessPaymentRequest;

public interface PaymentService {
    PaymentResponse processPayment(ProcessPaymentRequest request);

    PaymentResponse getPaymentById(Long id);
}
