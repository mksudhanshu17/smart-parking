package com.system.smartparking.payment.dto;

import com.system.smartparking.payment.entity.PaymentMethod;
import com.system.smartparking.payment.entity.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProcessPaymentRequest {
    @NotNull
    private Long bookingId;

    @NotNull
    private PaymentMethod paymentMethod;

    @NotNull
    private PaymentStatus paymentStatus = PaymentStatus.SUCCESS;
}
