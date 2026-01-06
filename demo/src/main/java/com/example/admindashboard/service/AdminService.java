package com.example.admindashboard.service;

import com.example.admindashboard.dto.DashboardStatsDTO;
import com.example.admindashboard.Model.ProjectTypeDistribution;
import com.example.admindashboard.repository.ProjectRepository;
import com.example.admindashboard.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
@Transactional(readOnly = true)
public class AdminService {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    // Constructor injection
    public AdminService(UserRepository userRepository, ProjectRepository projectRepository) {
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
    }

    public DashboardStatsDTO getDashboardStats() {
        DashboardStatsDTO stats = new DashboardStatsDTO();

        // Total Users
        stats.setTotalUsers(userRepository.countTotalUsers());

        // Active Projects
        stats.setActiveProjects(projectRepository.countActiveProjects());

        // Monthly Revenue
        BigDecimal revenue = projectRepository.calculateMonthlyRevenue();
        stats.setMonthlyRevenue(revenue != null ? revenue : BigDecimal.valueOf(185000));

        // System Health (mock data)
        stats.setSystemHealth(98.5);

        // Project Type Distribution - Create DTO object instead of Model
        DashboardStatsDTO.ProjectTypeDistributionDTO distributionDTO =
                new DashboardStatsDTO.ProjectTypeDistributionDTO();

        double webDev = 35.0;
        double mobileApps = 28.0;
        double other = 5.0;

        // Calculate remaining percentage for "Other"
        double total = webDev + mobileApps + other;
        if (total < 100) {
            other += (100 - total);
        }

        distributionDTO.setWebDevelopment(webDev);
        distributionDTO.setMobileApps(mobileApps);
        distributionDTO.setOther(other);

        stats.setProjectTypeDistribution(distributionDTO);

        return stats;
    }
}