package com.cip.payment_gateway_cip.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(
    name = "corebank-client",
    url = "${corebank.url}"
)
public interface CoreBankFeignClient {

    @PostMapping("/api/corebank/debit")
    Map<String, Object> debit(
            @RequestBody Map<String, Object> request
    );
}