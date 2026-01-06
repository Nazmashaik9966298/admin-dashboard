package com.example.admindashboard.Controller;

import com.example.admindashboard.dto.SettingsDTO;
import com.example.admindashboard.service.SettingsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/settings")
@CrossOrigin(origins = "*")
public class SettingsController {

    private final SettingsService settingsService;

    // Constructor injection
    public SettingsController(SettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @GetMapping
    public ResponseEntity<SettingsDTO> getSettings() {
        SettingsDTO settings = settingsService.getCurrentSettings();
        return ResponseEntity.ok(settings);
    }

    @PutMapping
    public ResponseEntity<SettingsDTO> updateSettings(@RequestBody SettingsDTO settingsDTO) {
        SettingsDTO updatedSettings = settingsService.updateSettings(settingsDTO);
        return ResponseEntity.ok(updatedSettings);
    }

    @PostMapping("/reset")
    public ResponseEntity<SettingsDTO> resetSettings() {
        SettingsDTO defaultSettings = settingsService.resetToDefault();
        return ResponseEntity.ok(defaultSettings);
    }

    @GetMapping("/maintenance")
    public ResponseEntity<Boolean> checkMaintenanceMode() {
        SettingsDTO settings = settingsService.getCurrentSettings();
        return ResponseEntity.ok(settings.isMaintenanceMode());
    }
}
