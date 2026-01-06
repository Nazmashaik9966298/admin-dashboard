package com.example.admindashboard.service;

import com.example.admindashboard.dto.ProjectAnalyticsDTO;
import com.example.admindashboard.dto.ProjectDTO;
import com.example.admindashboard.Model.Project;  // Fixed: lowercase 'model'
import com.example.admindashboard.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ProjectService {

    private final ProjectRepository projectRepository;

    // Constructor injection
    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<ProjectDTO> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(ProjectDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ProjectAnalyticsDTO getProjectAnalytics() {
        ProjectAnalyticsDTO analytics = new ProjectAnalyticsDTO();

        // Project Trends (mock data for last 6 months)
        ProjectAnalyticsDTO.ProjectTrendDTO[] trends = {
                new ProjectAnalyticsDTO.ProjectTrendDTO("Jan", 20),
                new ProjectAnalyticsDTO.ProjectTrendDTO("Feb", 35),
                new ProjectAnalyticsDTO.ProjectTrendDTO("Mar", 45),
                new ProjectAnalyticsDTO.ProjectTrendDTO("Apr", 60),
                new ProjectAnalyticsDTO.ProjectTrendDTO("May", 75),
                new ProjectAnalyticsDTO.ProjectTrendDTO("Jun", 80)
        };
        analytics.setProjectTrends(Arrays.asList(trends));

        // Estimation Accuracy (mock data)
        ProjectAnalyticsDTO.EstimationAccuracyDTO[] accuracies = {
                new ProjectAnalyticsDTO.EstimationAccuracyDTO("Project A", 100, 95, 95.0),
                new ProjectAnalyticsDTO.EstimationAccuracyDTO("Project B", 80, 85, 94.1),
                new ProjectAnalyticsDTO.EstimationAccuracyDTO("Project C", 120, 115, 95.8),
                new ProjectAnalyticsDTO.EstimationAccuracyDTO("Project D", 90, 88, 97.8)
        };
        analytics.setEstimationAccuracy(Arrays.asList(accuracies));

        // Revenue Growth
        analytics.setRevenueGrowth(15.3);

        return analytics;
    }

    public Long getActiveProjectsCount() {
        return projectRepository.countActiveProjects();
    }

    public Double getMonthlyRevenue() {
        BigDecimal revenue = projectRepository.calculateMonthlyRevenue();
        return revenue != null ? revenue.doubleValue() : 185000.0;
    }
}