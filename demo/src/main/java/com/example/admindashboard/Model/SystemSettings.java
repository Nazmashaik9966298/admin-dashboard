package com.example.admindashboard.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "system_settings")
public class SystemSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "maintenance_mode")
    private boolean maintenanceMode;

    @Column(name = "email_notifications")
    private boolean emailNotifications;

    @Column(name = "api_rate_limit")
    private Integer apiRateLimit;

    @Column(name = "session_timeout")
    private Integer sessionTimeout;

    // Constructors
    public SystemSettings() {
    }

    public SystemSettings(Long id, boolean maintenanceMode, boolean emailNotifications,
                          Integer apiRateLimit, Integer sessionTimeout) {
        this.id = id;
        this.maintenanceMode = maintenanceMode;
        this.emailNotifications = emailNotifications;
        this.apiRateLimit = apiRateLimit;
        this.sessionTimeout = sessionTimeout;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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