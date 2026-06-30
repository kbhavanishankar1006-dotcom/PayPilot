package com.paypilot.controller;
 
import java.util.Map;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.paypilot.entity.User;
import com.paypilot.service.UserService;
import com.paypilot.service.CaptchaService;
 
@RestController
@RequestMapping("/users")
public class UserController {
 
    @Autowired
    private UserService userService;
 
    @Autowired
    private CaptchaService captchaService;
 
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
 
        try {
            User saved = userService.signup(user);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Signup Failed");
        }
    }
 
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> data) {
 
        try {
            String email = data.get("email");
            String password = data.get("password");
            String captcha = data.get("captcha");
 
        
            if (false && !captchaService.verifyCaptcha(captcha)) { 
                return ResponseEntity.badRequest().body("Captcha Failed");
            }
            User user = userService.login(email, password);
 
            return ResponseEntity.ok(user);
 
        } catch (Exception e) {
            e.printStackTrace(); 
            return ResponseEntity.badRequest().body("Login Failed: " + e.getMessage()); // <--- AND UPDATE THIS
        }
    }
}
 