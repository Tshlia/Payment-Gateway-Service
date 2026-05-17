package com.cip.payment_gateway_cip.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/corebank")
public class CoreBankMockController {

    @PostMapping("/debit")
    public Map<String, Object> debit(
            @RequestBody Map<String, Object> request) {

        Double amount = Double.valueOf(
                request.get("amount").toString());

        // SIMULASI INSUFFICIENT BALANCE
        if (amount > 500000) {

            return Map.of(
                    "status", "FAILED",
                    "message", "Insufficient balance");
        }

        // SUCCESS
        return Map.of(
                "corebankReference", "CB123456789",
                "status", "SUCCESS");
    }
}