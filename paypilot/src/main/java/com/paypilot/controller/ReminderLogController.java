package com.paypilot.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.paypilot.entity.ReminderLog;
import com.paypilot.repository.ReminderLogRepository;
 
@RestController
@RequestMapping("/api/reminder-logs")
public class ReminderLogController {
 
    @Autowired
    private ReminderLogRepository repo;
 
    @GetMapping
    public List<ReminderLog> getAllLogs() {
        return repo.findAll();
    }
 
    @GetMapping("/user/{userId}")
    public List<ReminderLog> getByUser(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }
}
 