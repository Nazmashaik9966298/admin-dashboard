package com.example.admindashboard.dto;

public class SettingsDTO {
    private boolean maintenanceMode;
    private boolean emailNotifications;
    private Integer apiRateLimit;
    private Integer sessionTimeout;

    // Default constructor
    public SettingsDTO() {
    }

    // Parameterized constructor
    public SettingsDTO(boolean maintenanceMode, boolean emailNotifications,
                       Integer apiRateLimit, Integer sessionTimeout) {
        this.maintenanceMode = maintenanceMode;
        this.emailNotifications = emailNotifications;
        this.apiRateLimit = apiRateLimit;
        this.sessionTimeout = sessionTimeout;
    }

    // Getters and Setters
    public boolean isMaintenanceMode() {
        return maintenanceMode;
    }

    public void setMaintenanceMode(boolean maintenanceMode) {
        this.maintenanceMode = maintenanceMode;
    }

    public boolean isEmailNotifications() {
        return emailNotifications;
    }

    public void setEmailNotifications(boolean emailNotifications) {
        this.emailNotifications = emailNotifications;
    }

    public Integer getApiRateLimit() {
        return apiRateLimit;
    }

    public void setApiRateLimit(Integer apiRateLimit) {
        this.apiRateLimit = apiRateLimit;
    }

    public Integer getSessionTimeout() {
        return sessionTimeout;
    }

    public void setSessionTimeout(Integer sessionTimeout) {
        this.sessionTimeout = sessionTimeout;
    }
}