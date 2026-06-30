package com.paypilot.controller;
 
import com.paypilot.entity.Category;
import com.paypilot.entity.Frequency;
import com.paypilot.entity.PaymentMethod;
 
import org.springframework.web.bind.annotation.*;
 
@RestController
@RequestMapping("/api")
public class EnumController {
 
    @GetMapping("/categories")
    public Category[] getCategories() {
        return Category.values();
    }
 
    @GetMapping("/frequencies")
    public Frequency[] getFrequencies() {
        return Frequency.values();
    }
 
    @GetMapping("/payment_methods")
    public PaymentMethod[] getPaymentMethods() {
        return PaymentMethod.values();
    }
}

 