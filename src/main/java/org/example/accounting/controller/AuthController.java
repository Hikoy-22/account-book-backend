package org.example.accounting.controller;

import org.example.accounting.dto.*;
import org.example.accounting.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest loginRequest) {
        JwtResponse resp = userService.login(loginRequest);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest signupRequest) {
        String msg = userService.register(signupRequest);
        return ResponseEntity.ok(msg);
    }
}
