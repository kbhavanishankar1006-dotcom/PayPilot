package com.paypilot.repository;
 
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.paypilot.entity.ReminderSetting;
 
public interface ReminderSettingRepository extends JpaRepository<ReminderSetting, Long> {
 
    List<ReminderSetting> findByUserId(Long userId);
}
 