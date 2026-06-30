package com.paypilot.entity;
 
import jakarta.persistence.*;
import java.time.LocalDate;
 
@Entity
@Table(name = "payments")
public class Payment {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private Long userId;
    private Long billId;
    private Double amount;
 
    private LocalDate scheduledDate;
 
    private String method;
 
    public Long getId() {
        return id;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public Long getUserId() {
        return userId;
    }
 
    public void setUserId(Long userId) {
        this.userId = userId;
    }
 
    public Long getBillId() {
        return billId;
    }
 
    public void setBillId(Long billId) {
        this.billId = billId;
    }
 
    public Double getAmount() {
        return amount;
    }
 
    public void setAmount(Double amount) {
        this.amount = amount;
    }
 
    public LocalDate getScheduledDate() {
        return scheduledDate;
    }
 
    public void setScheduledDate(LocalDate scheduledDate) {
        this.scheduledDate = scheduledDate;
    }
 
    public String getMethod() {
        return method;
    }
 
    public void setMethod(String method) {
        this.method = method;
    }
}