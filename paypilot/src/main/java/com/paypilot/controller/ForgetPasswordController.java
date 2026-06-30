package com.paypilot.controller;
 
import java.util.Map;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.paypilot.service.ForgetPasswordService;
 
@RestController
@RequestMapping("/api")
public class ForgetPasswordController {
 
    @Autowired
    private ForgetPasswordService service;
 
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestBody Map<String, String> body) {
 
        try {
            service.generateAndSendOTP(body.get("email"));
            return ResponseEntity.ok("OTP Sent");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("User Not Found");
        }
    }
 
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> body) {
 
        try {
            service.verifyOtpAndReset(
                body.get("email"),
                body.get("otp"),
                body.get("newPassword")
            );
            return ResponseEntity.ok("Password Reset Success");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid OTP");
        }
    }
}
 