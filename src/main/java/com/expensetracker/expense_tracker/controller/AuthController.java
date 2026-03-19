package com.expensetracker.expense_tracker.controller;

import com.expensetracker.expense_tracker.dto.AuthRequest;
import com.expensetracker.expense_tracker.dto.AuthResponse;
import com.expensetracker.expense_tracker.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/signup")
    public void signup(@RequestBody AuthRequest request) {
        service.signup(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        String token = service.login(request);
        return new AuthResponse(token);
    }
}
