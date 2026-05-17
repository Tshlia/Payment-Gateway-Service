package com.cip.payment_gateway_cip.dto;

import lombok.Builder;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@Builder
public class PaymentResponseDto {
    private String transactionId;
    private String orderId;
    private String status;
    private String corebankReference;
    private String billerReference;
    private String message;
}
