package com.paypilot.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.paypilot.entity.Payment;
import com.paypilot.service.PaymentService;
 
@RestController
@RequestMapping("/api/payments")
public class PaymentController {
 
    @Autowired
    private PaymentService service;
 
    @PostMapping
    public Payment add(@RequestBody Payment payment) {
        return service.addPayment(payment);
    }
 
    @GetMapping
    public List<Payment> getAll() {
        return service.getAllPayments();
    }
 
    @GetMapping("/user/{userId}")
    public List<Payment> getByUser(@PathVariable Long userId) {
        return service.getPaymentsByUserId(userId);
    }
 
    @PutMapping("/{id}")
    public Payment update(@PathVariable Long id, @RequestBody Payment payment) {
        return service.updatePayment(id, payment);
    }
 
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deletePayment(id);
        return "Deleted";
    }
}
 