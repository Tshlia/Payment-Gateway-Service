package com.cip.payment_gateway_cip.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cip.payment_gateway_cip.dto.PaymentRequestDto;
import com.cip.payment_gateway_cip.dto.PaymentResponseDto;
import com.cip.payment_gateway_cip.service.PaymentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponseDto createPayment(
            @RequestBody PaymentRequestDto request
    ) {

        return paymentService.createPayment(request);
    }

    @GetMapping("/{id}")
    public PaymentResponseDto getPayment(
            @PathVariable UUID id
    ) {

        return paymentService.getPaymentById(id);
    }
}
