package com.paypilot.controller;
 
import java.util.*;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.paypilot.entity.ReminderSetting;
import com.paypilot.entity.Bill;
import com.paypilot.service.ReminderSettingService;
import com.paypilot.service.BillService;
 
@RestController
@RequestMapping("/api/reminders")
public class ReminderSettingController {
 
    @Autowired
    private ReminderSettingService service;
 
    @Autowired
    private BillService billService;
 
    @PostMapping
    public ReminderSetting add(@RequestBody ReminderSetting setting) {
        return service.add(setting);
    }
 
    @GetMapping
    public List<ReminderSetting> getAll() {
        return service.getAll();
    }
 
    @GetMapping("/user/{userId}")
    public List<ReminderSetting> getByUser(@PathVariable Long userId) {
        return service.getByUserId(userId);
    }
 
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
 
    @GetMapping("/due/{userId}")
    public List<String> getReminders(@PathVariable Long userId) {
 
        List<Bill> bills = billService.getBillsByUserId(userId);
        List<String> result = new ArrayList<>();
 
        for (Bill b : bills) {
            result.add("Reminder for " + b.getTitle());
        }
 
        return result;
    }
}
 