package com.paypilot.service;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.paypilot.entity.Payment;
import com.paypilot.entity.ScheduledPayment;
import com.paypilot.repository.PaymentRepository;
import com.paypilot.repository.ScheduledPaymentRepository;
 
@Service
public class PaymentService {
 
    @Autowired
    private PaymentRepository repo;
 
    @Autowired
    private ScheduledPaymentRepository scheduledPaymentRepository;
 
    public Payment addPayment(Payment payment) {
 
        Payment saved = repo.save(payment);
 
        List<ScheduledPayment> list = scheduledPaymentRepository.findByUserId(payment.getUserId());
 
        for (ScheduledPayment sp : list) {
            if (sp.getBillId().equals(payment.getBillId())) {
                sp.setIsPaid(true);
                scheduledPaymentRepository.save(sp);
            }
        }
 
        return saved;
    }
 
    public List<Payment> getAllPayments() {
        return repo.findAll();
    }
 
    public List<Payment> getPaymentsByUserId(Long userId) {
        return repo.findByUserIdOrderByScheduledDateAsc(userId);
    }
 
    public Payment updatePayment(Long id, Payment payment) {
 
        Payment existing = repo.findById(id).orElse(null);
 
        if (existing == null) {
            throw new RuntimeException("Payment not found");
        }
 
        existing.setAmount(payment.getAmount());
        existing.setMethod(payment.getMethod());
        existing.setScheduledDate(payment.getScheduledDate());
 
        return repo.save(existing);
    }
 
    public void deletePayment(Long id) {
 
        if (!repo.existsById(id)) {
            throw new RuntimeException("Payment not found");
        }
 
        repo.deleteById(id);
    }
}
 