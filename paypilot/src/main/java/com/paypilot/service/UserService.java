package com.paypilot.service;
 
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.paypilot.entity.User;
import com.paypilot.repository.UserRepository;
 
@Service
public class UserService {
 
    @Autowired
    private UserRepository userRepository;
 
    public User signup(User user) {
 
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
 
        if (existing.isPresent()) {
            throw new RuntimeException("User already exists");
        }
 
        return userRepository.save(user);
    }
 
    public User login(String email, String password) {
 
        Optional<User> user = userRepository.findByEmail(email);
 
        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
 
        if (!user.get().getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }
 
        return user.get();
    }
 
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
 