package org.example.bai2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @PostMapping("/api/auth/register")
    public String register() {
        return "Registered successfully (no auth)";
    }

    @PostMapping("/api/auth/login")
    public String login() {
        return "Login successfully (no auth)";
    }

    @GetMapping("/api/customers")
    public String getCustomers() {
        return "Customer's data (auth)";
    }
}
