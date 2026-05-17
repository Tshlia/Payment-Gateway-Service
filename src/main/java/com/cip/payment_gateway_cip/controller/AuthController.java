package com.cip.payment_gateway_cip.controller;

import com.cip.payment_gateway_cip.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
     private final JwtService jwtService;

    @PostMapping("/login")
    public Map<String, String> login(
            @RequestBody Map<String, String> request
    ) {

        String username =
                request.get("username");

        String password =
                request.get("password");

        // SIMPLE DUMMY LOGIN
        if ("admin".equals(username)
                && "password".equals(password)) {

            String token =
                    jwtService.generateToken(username);

            return Map.of(
                    "token",
                    token
            );
        }

        throw new RuntimeException(
                "Invalid username/password"
        );
    }
}
