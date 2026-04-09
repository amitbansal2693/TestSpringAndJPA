package com.example.security;

import org.springframework.stereotype.Component;

@Component
public class AuthService {
    public boolean isUserAuthorized() {
        return true; // toggle this to false to test
    }
}
