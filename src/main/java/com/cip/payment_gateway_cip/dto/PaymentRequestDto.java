package com.cip.payment_gateway_cip.dto;

import java.math.BigDecimal;

import com.cip.payment_gateway_cip.enums.ChannelEnum;

import lombok.Data;

@Data
public class PaymentRequestDto {
    
    private String orderId;

    private ChannelEnum channel;

    private BigDecimal amount;

    private String account;

    private String currency;

    private String paymentMethod;
}
