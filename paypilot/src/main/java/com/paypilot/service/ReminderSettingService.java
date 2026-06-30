package com.paypilot.service;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.paypilot.entity.ReminderSetting;
import com.paypilot.repository.ReminderSettingRepository;
 
@Service
public class ReminderSettingService {
 
    @Autowired
    private ReminderSettingRepository repo;
 
    public ReminderSetting add(ReminderSetting r) {
        return repo.save(r);
    }
 
    public List<ReminderSetting> getAll() {
        return repo.findAll();
    }
 
    public List<ReminderSetting> getByUserId(Long userId) {
        return repo.findByUserId(userId);
    }
 
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
 