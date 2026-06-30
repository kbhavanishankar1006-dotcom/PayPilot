package com.paypilot.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.paypilot.entity.Payment;   

public interface PaymentRepository extends JpaRepository<Payment, Long> {

   List<Payment> findByUserIdOrderByScheduledDateAsc(Long userId);

   void deleteByBillId(Long billId);
}

 