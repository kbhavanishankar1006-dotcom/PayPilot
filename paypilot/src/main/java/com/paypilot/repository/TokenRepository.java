package com.paypilot.repository;
 
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.paypilot.entity.PasswordResetToken;
 
public interface TokenRepository extends JpaRepository<PasswordResetToken, Long> {
 
    List<PasswordResetToken> findByUserId(Long userId);
}
 