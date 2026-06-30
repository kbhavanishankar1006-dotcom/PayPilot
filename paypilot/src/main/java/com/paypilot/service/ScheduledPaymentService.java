package com.paypilot.service;
 
import java.time.LocalDate;
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.paypilot.entity.ScheduledPayment;
import com.paypilot.entity.Payment;
import com.paypilot.entity.Bill;
import com.paypilot.repository.ScheduledPaymentRepository;
 
@Service
public class ScheduledPaymentService {
 
    @Autowired
    private ScheduledPaymentRepository repo;
 
    @Autowired
    private PaymentService paymentService;
 
    public ScheduledPayment schedulePayment(ScheduledPayment sp) {
        return repo.save(sp);
    }
 
    public List<ScheduledPayment> getAllScheduledPayments() {
        return repo.findAll();
    }
 
    public List<ScheduledPayment> getPaymentsByUserId(Long userId) {
        return repo.findByUserId(userId);
    }
 
    public ScheduledPayment getById(Long id) {
        return repo.findById(id).orElse(null);
    }
 
    public void createScheduledPaymentFromBill(Bill bill) {
 
        if (bill == null) {
            return;
        }
 
        ScheduledPayment sp = new ScheduledPayment();
 
        sp.setUserId(bill.getUserId());
        sp.setBillId(bill.getId());
        sp.setAmount(bill.getAmount());
        sp.setScheduledDate(bill.getDueDate());
        sp.setPaymentMethod(bill.getPaymentMethod());
 
        repo.save(sp);
    }
 
    public void markAsPaid(Long id) {
 
        ScheduledPayment sp = repo.findById(id).orElse(null);
 
        if (sp == null) {
            throw new RuntimeException("Not found");
        }
 
        Payment payment = new Payment();
 
        payment.setBillId(sp.getBillId());
        payment.setUserId(sp.getUserId());
        payment.setAmount(sp.getAmount());
        payment.setMethod(sp.getPaymentMethod());
        payment.setScheduledDate(LocalDate.now());
 
        paymentService.addPayment(payment);
 
        sp.setIsPaid(true);
        repo.save(sp);
    }
 
    public ScheduledPayment updatePayment(Long id, ScheduledPayment updated) {
 
        ScheduledPayment existing = repo.findById(id).orElse(null);
 
        if (existing == null) {
            throw new RuntimeException("Not found");
        }
 
        existing.setBillId(updated.getBillId());
        existing.setAmount(updated.getAmount());
        existing.setPaymentMethod(updated.getPaymentMethod());
        existing.setScheduledDate(updated.getScheduledDate());
 
        return repo.save(existing);
    }
 
    public void deletePayment(Long id) {
        repo.deleteById(id);
    }
} 