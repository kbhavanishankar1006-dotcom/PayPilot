package com.paypilot.repository;
 
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.paypilot.entity.Bill;
 
public interface BillRepository extends JpaRepository<Bill, Long> {
 
    List<Bill> findByCategoryIgnoreCase(String category);
 
    List<Bill> findByUserId(Long userId);
 
    List<Bill> findByUserIdAndCategory(Long userId, String category);
 
    int deleteByIdAndUserIdAndPaymentMethodAndAmount(Long id,
                                                     Long userId,
                                                     String paymentMethod,
                                                     Double amount);
}
 