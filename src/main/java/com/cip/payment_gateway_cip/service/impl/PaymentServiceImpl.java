package com.cip.payment_gateway_cip.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.cip.payment_gateway_cip.feign.BillerFeignClient;
import com.cip.payment_gateway_cip.feign.CoreBankFeignClient;

import com.cip.payment_gateway_cip.dto.PaymentRequestDto;
import com.cip.payment_gateway_cip.dto.PaymentResponseDto;
import com.cip.payment_gateway_cip.entity.Transaction;
import com.cip.payment_gateway_cip.enums.StatusEnum;
import com.cip.payment_gateway_cip.repository.TransactionRepository;
import com.cip.payment_gateway_cip.service.PaymentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final TransactionRepository transactionRepository;
    private final CoreBankFeignClient coreBankFeignClient;
    private final BillerFeignClient billerFeignClient;

    @Override
    public PaymentResponseDto createPayment(
            PaymentRequestDto request) {

        Transaction transaction = Transaction.builder()
                .orderId(request.getOrderId())
                .channel(request.getChannel())
                .amount(request.getAmount())
                .account(request.getAccount())
                .currency(request.getCurrency())
                .paymentMethod(request.getPaymentMethod())
                .status(StatusEnum.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // COREBANK
        Map<String, Object> corebankResponse = coreBankFeignClient.debit(
                Map.of(
                        "amount", request.getAmount()));

        String corebankStatus = corebankResponse.get("status")
                .toString();

        // FAILED
        if ("FAILED".equals(corebankStatus)) {

            transaction.setStatus(StatusEnum.FAILED);

            transactionRepository.save(transaction);

            return PaymentResponseDto.builder()
                    .transactionId(
                            transaction.getId().toString())
                    .orderId(transaction.getOrderId())
                    .status(StatusEnum.FAILED.name())
                    .message(
                            corebankResponse.get("message")
                                    .toString())
                    .build();
        }

        // SUCCESS
        String corebankReference = corebankResponse.get("corebankReference")
                .toString();

        transaction.setCorebankReference(
                corebankReference);

        // BILLER
        Map<String, Object> billerResponse = billerFeignClient.pay(
                Map.of(
                        "orderId", request.getOrderId(),
                        "amount", request.getAmount(),
                        "paymentMethod",
                        request.getPaymentMethod()));

        String billerStatus = billerResponse.get("status")
                .toString();

        // BILLER FAILED
        if ("FAILED".equals(billerStatus)) {

            transaction.setStatus(StatusEnum.FAILED);

            transactionRepository.save(transaction);

            return PaymentResponseDto.builder()
                    .transactionId(
                            transaction.getId().toString())
                    .orderId(transaction.getOrderId())
                    .status(StatusEnum.FAILED.name())
                    .message("Biller payment failed")
                    .build();
        }

        String billerReference = billerResponse.get("billerReference")
                .toString();

        transaction.setBillerReference(
                billerReference);

        // FINAL SUCCESS
        transaction.setStatus(StatusEnum.SUCCESS);

        transactionRepository.save(transaction);

        return PaymentResponseDto.builder()
                .transactionId(
                        transaction.getId().toString())
                .orderId(transaction.getOrderId())
                .status(StatusEnum.SUCCESS.name())
                .corebankReference(corebankReference)
                .billerReference(billerReference)
                .build();
    }

    @Override
    public PaymentResponseDto getPaymentById(UUID id) {

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow();

        return PaymentResponseDto.builder()
                .transactionId(transaction.getId().toString())
                .orderId(transaction.getOrderId())
                .status(transaction.getStatus().name())
                .corebankReference(
                        transaction.getCorebankReference())
                .billerReference(
                        transaction.getBillerReference())
                .build();
    }
}