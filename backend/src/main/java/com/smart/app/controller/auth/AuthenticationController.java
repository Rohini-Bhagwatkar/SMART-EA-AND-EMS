package com.smart.app.controller.auth;

import com.smart.app.service.AuthenticationService;
import com.smart.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthenticationController {

    private final AuthenticationService service;
    private final UserRepository repository;

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody RegisterRequest request) {
        try {
            // Check if user already exists
            if (repository.findByEmail(request.getEmail()).isPresent()) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Email already registered");
                return ResponseEntity.badRequest().body(error);
            }
            
            AuthenticationResponse response = service.register(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Registration failed: " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PostMapping("/register/bank")
    public ResponseEntity<AuthenticationResponse> registerBank(
            @RequestBody BankRegisterRequest request) {
        try {
            return ResponseEntity.ok(service.registerBank(request));
        } catch (Exception e) {
            throw new RuntimeException("Bank registration failed: " + e.getMessage());
        }
    }

    @PostMapping("/authenticate")
    public ResponseEntity<?> authenticate(
            @RequestBody AuthenticationRequest request) {
        try {
            AuthenticationResponse response = service.authenticate(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid email or password");
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PostMapping("/forgot-password/email")
    public ResponseEntity<Map<String, String>> getSecurityQuestion(
            @RequestBody ForgotPasswordRequest request) {
        try {
            String question = service.getSecurityQuestion(request.getEmail());
            Map<String, String> response = new HashMap<>();
            response.put("securityQuestion", question);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new RuntimeException("Email not found or no security question set");
        }
    }

    @PostMapping("/forgot-password/verify")
    public ResponseEntity<Map<String, String>> verifySecurityAnswer(
            @RequestBody SecurityAnswerRequest request) {
        try {
            System.out.println("Verifying security answer for email: " + request.getEmail());
            System.out.println("Provided answer: " + request.getSecurityAnswer());
            
            boolean isValid = service.verifySecurityAnswer(request.getEmail(), request.getSecurityAnswer());
            if (isValid) {
                Map<String, String> response = new HashMap<>();
                response.put("message", "Security answer verified");
                return ResponseEntity.ok(response);
            } else {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Incorrect security answer");
                return ResponseEntity.badRequest().body(errorResponse);
            }
        } catch (Exception e) {
            System.out.println("Error verifying security answer: " + e.getMessage());
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @PostMapping("/forgot-password/reset")
    public ResponseEntity<Map<String, String>> resetPassword(
            @RequestBody ResetPasswordRequest request) {
        try {
            service.resetPassword(request.getEmail(), request.getNewPassword());
            Map<String, String> response = new HashMap<>();
            response.put("message", "Password reset successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new RuntimeException("Failed to reset password");
        }
    }
}
