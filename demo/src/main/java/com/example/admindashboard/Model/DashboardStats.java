package com.example.admindashboard.Model;

import com.example.admindashboard.Model.ProjectTypeDistribution;

import java.math.BigDecimal;

public class DashboardStats {
    private Long totalUsers;
    private Long activeProjects;
    private BigDecimal monthlyRevenue;
    private Double systemHealth;
    private ProjectTypeDistribution projectTypeDistribution;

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

    public ProjectTypeDistribution getProjectTypeDistribution() {
        return projectTypeDistribution;
    }

    public void setProjectTypeDistribution(ProjectTypeDistribution projectTypeDistribution) {
        this.projectTypeDistribution = projectTypeDistribution;
    }
}
