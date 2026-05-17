package com.cip.payment_gateway_cip.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(
    name = "biller-client",
    url = "${biller.url}"
)
public interface BillerFeignClient {
    
    @PostMapping("/api/biller/pay")
    Map<String, Object> pay (@RequestBody Map<String, Object> request);
}
