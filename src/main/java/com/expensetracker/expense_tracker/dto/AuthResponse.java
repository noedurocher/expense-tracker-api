package com.expensetracker.expense_tracker.dto;

public class AuthResponse {
    public String token;
    public AuthResponse(String token){
        this.token=token;
    }

    public String getToken() {
        return token;
    }
}
