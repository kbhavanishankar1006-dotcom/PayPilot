package com.paypilot.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bills")
public class Bill {
    @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String category;
    private double amount;
    private LocalDate dueDate;
    private Long userId;
    private boolean recurring;
    private String frequency;
    private boolean paid;
    private boolean snoozeReminders;
    private boolean autoPayEnabled;
    private LocalDate nextDueDate;
    private String paymentMethod;
    // Default constructor
    public Bill() {
    }
    // Parameterized constructor
    public Bill(String title, String category, double amount, LocalDate dueDate, Long userId,
                boolean recurring, String frequency, boolean paid,
                boolean snoozeReminders, boolean autoPayEnabled, String paymentMethod) {
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.dueDate = dueDate;
        this.userId = userId;
        this.recurring = recurring;
        this.frequency = frequency;
        this.paid = paid;
        this.snoozeReminders = snoozeReminders;
        this.autoPayEnabled = autoPayEnabled;
        this.paymentMethod = paymentMethod;
    }

   // Getters and setters

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
       return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
   public String getCategory() {
       return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
   public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public Long getUserId() {
       return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public boolean isRecurring() {
        return recurring;
    }
    public void setRecurring(boolean recurring) {
        this.recurring = recurring;
    }
    public String getFrequency() {
        return frequency;
    }
    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }
    public boolean isPaid() {
        return paid;
    }
    public void setPaid(boolean paid) {
        this.paid = paid;
    }
    public boolean isSnoozeReminders() {
        return snoozeReminders;
    }
    public void setSnoozeReminders(boolean snoozeReminders) {
        this.snoozeReminders = snoozeReminders;
    }

   public boolean isAutoPayEnabled() {
        return autoPayEnabled;
    }
    public void setAutoPayEnabled(boolean autoPayEnabled) {
        this.autoPayEnabled = autoPayEnabled;
    }
   public LocalDate getNextDueDate() {
        return nextDueDate;
    }
   public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}

