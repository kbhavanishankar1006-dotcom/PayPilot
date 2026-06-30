package com.paypilot.repository;
 
import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import com.paypilot.entity.ScheduledPayment;
 
public interface ScheduledPaymentRepository extends JpaRepository<ScheduledPayment, Long> {
 
    List<ScheduledPayment> findByUserId(Long userId);
 
    List<ScheduledPayment> findByScheduledDate(LocalDate scheduledDate);
 
    void deleteByBillId(Long billId);
 
    List<ScheduledPayment> findByUserIdAndIsPaidFalse(Long userId);
 
    List<ScheduledPayment> findByUserIdAndIsPaidTrue(Long userId);
}
 