package com.paypilot.service;
 
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.paypilot.entity.PasswordResetToken;
import com.paypilot.entity.User;
import com.paypilot.repository.TokenRepository;
import com.paypilot.repository.UserRepository;
 
@Service
public class ForgetPasswordService {
 
    @Autowired
    private UserRepository userRepo;
 
    @Autowired
    private TokenRepository tokenRepo;
 
    @Autowired
    private EmailService emailService;
 
    private String currEmail;
 
    public void generateAndSendOTP(String email) {
 
        Optional<User> user = userRepo.findByEmail(email);
 
        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
 
        User u = user.get();
        currEmail = u.getEmail();
 
        int otpInt = (int)(Math.random() * 900000) + 100000;
        String otp = String.valueOf(otpInt);
 
        PasswordResetToken record = new PasswordResetToken();
        record.setUserId(u.getId());
        record.setOTP(otp);
        record.setExpiryDate(LocalDateTime.now().plusMinutes(10));
 
        tokenRepo.save(record);
 
        String text = "OTP: " + otp;
        emailService.send(email, "Reset Password", text);
    }
 
    public void verifyOtpAndReset(String email, String otp, String newPassword) {
 
        Optional<User> user = userRepo.findByEmail(email);
 
        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
 
        User u = user.get();
 
        List<PasswordResetToken> list = tokenRepo.findByUserId(u.getId());
 
        if (list.isEmpty()) {
            throw new RuntimeException("No OTP found");
        }
 
        PasswordResetToken latest = list.get(0);
 
        if (!latest.getOTP().equals(otp) || latest.isExpired()) {
            throw new RuntimeException("Invalid OTP");
        }
 
        u.setPassword(newPassword);
        userRepo.save(u);
    }
}
 