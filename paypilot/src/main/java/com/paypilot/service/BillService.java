package com.paypilot.service;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.paypilot.entity.Bill;
import com.paypilot.repository.BillRepository;
import com.paypilot.repository.PaymentRepository;
import com.paypilot.repository.ScheduledPaymentRepository;
 
@Service
public class BillService {
 
    @Autowired
    private BillRepository billRepository;
 
    @Autowired
    private PaymentRepository paymentRepository;
 
    @Autowired
    private ScheduledPaymentRepository scheduledPaymentRepository;
 
    public Bill addBill(Bill bill) {
        return billRepository.save(bill);
    }
 
    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }
 
    public Bill getBillById(Long id) {
        return billRepository.findById(id).orElse(null);
    }
 
    public List<Bill> getBillsByUserId(Long userId) {
        return billRepository.findByUserId(userId);
    }
 
    public List<Bill> getBillsByUserIdAndCategory(Long userId, String category) {
        return billRepository.findByUserIdAndCategory(userId, category);
    }
 
    public List<Bill> getBillsByCategory(String category) {
        return billRepository.findByCategoryIgnoreCase(category);
    }
 
    public Bill updateBill(Bill bill) {
        return billRepository.save(bill);
    }
 
    public void deleteBillById(Long billId) {
        paymentRepository.deleteByBillId(billId);
        scheduledPaymentRepository.deleteByBillId(billId);
        billRepository.deleteById(billId);
    }
}