package com.cems.service;

import com.cems.model.Setup;
import com.cems.repository.SetupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SetupService {
    
    @Autowired
    private SetupRepository setupRepository;
    
    public String getConfigValue(String configKey) {
        return setupRepository.findByConfigKey(configKey)
                .map(Setup::getConfigValue)
                .orElse("");
    }
    
    public void setConfigValue(String configKey, String configValue, String description) {
        Optional<Setup> existing = setupRepository.findByConfigKey(configKey);
        
        if (existing.isPresent()) {
            Setup config = existing.get();
            config.setConfigValue(configValue);
            if (description != null) {
                config.setDescription(description);
            }
            setupRepository.save(config);
        } else {
            Setup config = new Setup();
            config.setConfigKey(configKey);
            config.setConfigValue(configValue);
            config.setDescription(description);
            setupRepository.save(config);
        }
    }
    
    public List<Setup> getAllConfig() {
        return setupRepository.findAll();
    }
}
