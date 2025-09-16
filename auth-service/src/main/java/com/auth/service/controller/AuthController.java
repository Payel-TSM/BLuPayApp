package com.auth.service.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.service.entity.Login;
import com.auth.service.repository.LoginRepository;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private LoginRepository loginRepository;

    //Login API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        return loginRepository.findByUsernameAndPassword(username, password)
                .map(login -> ResponseEntity.ok(Map.of(
                        "message", "Login successful",
                        "role", login.getRole(),
                        "customerId", login.getCustomerId(),
                        "employeeId", login.getEmployeeId()
                )))
                .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid credentials")));
    }

    //Internal API for creating customer login
    @PostMapping("/register-customer-login")
    public ResponseEntity<?> registerCustomerLogin(@RequestBody Login login) {
        login.setRole("CUSTOMER");
        Login saved = loginRepository.save(login);
        return ResponseEntity.ok(saved);
    }
}
