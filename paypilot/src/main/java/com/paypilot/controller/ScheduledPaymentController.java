package com.paypilot.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.paypilot.entity.ScheduledPayment;
import com.paypilot.service.ScheduledPaymentService;
 
@RestController
@RequestMapping("/api/scheduled-payments")
public class ScheduledPaymentController {
 
    @Autowired
    private ScheduledPaymentService service;
 
    @PostMapping
    public ScheduledPayment add(@RequestBody ScheduledPayment sp) {
        return service.schedulePayment(sp);
    }
 
    @GetMapping
    public List<ScheduledPayment> getAll() {
        return service.getAllScheduledPayments();
    }
 
    @GetMapping("/user/{userId}")
    public List<ScheduledPayment> getByUser(@PathVariable Long userId) {
        return service.getPaymentsByUserId(userId);
    }
 
    @PutMapping("/{id}")
    public ScheduledPayment update(@PathVariable Long id, @RequestBody ScheduledPayment sp) {
        return service.updatePayment(id, sp);
    }
 
    @PutMapping("/mark/{id}")
    public String markPaid(@PathVariable Long id) {
 
        service.markAsPaid(id);
 
        return "Payment Marked as Paid";
    }
 
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
 
        service.deletePayment(id);
 
        return "Deleted Successfully";
    }
}
 