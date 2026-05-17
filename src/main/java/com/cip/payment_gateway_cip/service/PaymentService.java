package com.cip.payment_gateway_cip.service;

import java.util.UUID;

import com.cip.payment_gateway_cip.dto.PaymentRequestDto;
import com.cip.payment_gateway_cip.dto.PaymentResponseDto;

public interface PaymentService {

    PaymentResponseDto createPayment(
            PaymentRequestDto request
    );

    PaymentResponseDto getPaymentById(
            UUID id
    );
}

