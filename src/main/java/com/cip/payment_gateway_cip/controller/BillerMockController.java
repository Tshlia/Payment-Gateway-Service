package com.cip.payment_gateway_cip.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/biller")
public class BillerMockController {

    @PostMapping("/pay")
    public Map<String, Object> pay(
            @RequestBody Map<String, Object> request
    ) {

        return Map.of(
                "billerReference", "BILLER987654321",
                "status", "SUCCESS"
        );
    }
}