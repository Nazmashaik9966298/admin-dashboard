package com.example.admindashboard.dto;

import java.math.BigDecimal;

public class DashboardStatsDTO {
    private Long totalUsers;
    private Long activeProjects;
    private BigDecimal monthlyRevenue;
    private Double systemHealth;
    private ProjectTypeDistributionDTO projectTypeDistribution;

    // Getters and Setters
    public Long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(Long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public Long getActiveProjects() {
        return activeProjects;
    }

    public void setActiveProjects(Long activeProjects) {
        this.activeProjects = activeProjects;
    }

    public BigDecimal getMonthlyRevenue() {
        return monthlyRevenue;
    }

    public void setMonthlyRevenue(BigDecimal monthlyRevenue) {
        this.monthlyRevenue = monthlyRevenue;
    }

    public Double getSystemHealth() {
        return systemHealth;
    }

    public void setSystemHealth(Double systemHealth) {
        this.systemHealth = systemHealth;
    }

    public ProjectTypeDistributionDTO getProjectTypeDistribution() {
        return projectTypeDistribution;
    }

    // Fixed: Changed parameter type from ProjectTypeDistribution to ProjectTypeDistributionDTO
    public void setProjectTypeDistribution(ProjectTypeDistributionDTO projectTypeDistribution) {
        this.projectTypeDistribution = projectTypeDistribution;
    }

    // Inner static class: ProjectTypeDistributionDTO
    public static class ProjectTypeDistributionDTO {
        private double webDevelopment;
        private double mobileApps;
        private double other;

        // Getters and Setters
        public double getWebDevelopment() {
            return webDevelopment;
        }

        public void setWebDevelopment(double webDevelopment) {
            this.webDevelopment = webDevelopment;
        }

        public double getMobileApps() {
            return mobileApps;
        }

        public void setMobileApps(double mobileApps) {
            this.mobileApps = mobileApps;
        }

        public double getOther() {
            return other;
        }

        public void setOther(double other) {
            this.other = other;
        }
    }
}