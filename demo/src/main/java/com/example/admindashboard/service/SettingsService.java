package com.example.admindashboard.service;

import com.example.admindashboard.dto.SettingsDTO;
import com.example.admindashboard.Model.SystemSettings;  // Fixed: lowercase 'model'
import com.example.admindashboard.repository.SystemSettingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SettingsService {

    private final SystemSettingRepository settingsRepository;

    // Constructor injection
    public SettingsService(SystemSettingRepository settingsRepository) {
        this.settingsRepository = settingsRepository;
    }

    @Transactional(readOnly = true)
    public SettingsDTO getCurrentSettings() {
        SystemSettings settings = getOrCreateDefaultSettings();
        return convertToDTO(settings);
    }

    @Transactional
    public SettingsDTO updateSettings(SettingsDTO settingsDTO) {
        SystemSettings settings = getOrCreateDefaultSettings();

        settings.setMaintenanceMode(settingsDTO.isMaintenanceMode());
        settings.setEmailNotifications(settingsDTO.isEmailNotifications());
        settings.setApiRateLimit(settingsDTO.getApiRateLimit());
        settings.setSessionTimeout(settingsDTO.getSessionTimeout());

        SystemSettings savedSettings = settingsRepository.save(settings);
        return convertToDTO(savedSettings);
    }

    @Transactional
    public SettingsDTO resetToDefault() {
        SystemSettings defaultSettings = createDefaultSettings();
        SystemSettings savedSettings = settingsRepository.save(defaultSettings);
        return convertToDTO(savedSettings);
    }

    private SystemSettings getOrCreateDefaultSettings() {
        return settingsRepository.findFirstByOrderByIdAsc()
                .orElseGet(this::createDefaultSettings);
    }

    private SystemSettings createDefaultSettings() {
        SystemSettings settings = new SystemSettings();
        settings.setMaintenanceMode(false);
        settings.setEmailNotifications(true);
        settings.setApiRateLimit(1000);
        settings.setSessionTimeout(60);
        return settings;
    }

    private SettingsDTO convertToDTO(SystemSettings settings) {
        SettingsDTO dto = new SettingsDTO();
        dto.setMaintenanceMode(settings.isMaintenanceMode());
        dto.setEmailNotifications(settings.isEmailNotifications());
        dto.setApiRateLimit(settings.getApiRateLimit());
        dto.setSessionTimeout(settings.getSessionTimeout());
        return dto;
    }
}
