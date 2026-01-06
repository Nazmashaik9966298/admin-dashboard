package com.example.admindashboard.dto;

import java.util.List;

public class ProjectAnalyticsDTO {
    private List<ProjectTrendDTO> projectTrends;
    private List<EstimationAccuracyDTO> estimationAccuracy;
    private double revenueGrowth;

    // Getters and Setters
    public List<ProjectTrendDTO> getProjectTrends() {
        return projectTrends;
    }

    public void setProjectTrends(List<ProjectTrendDTO> projectTrends) {
        this.projectTrends = projectTrends;
    }

    public List<EstimationAccuracyDTO> getEstimationAccuracy() {
        return estimationAccuracy;
    }

    public void setEstimationAccuracy(List<EstimationAccuracyDTO> estimationAccuracy) {
        this.estimationAccuracy = estimationAccuracy;
    }

    public double getRevenueGrowth() {
        return revenueGrowth;
    }

    public void setRevenueGrowth(double revenueGrowth) {
        this.revenueGrowth = revenueGrowth;
    }

    // Inner static class: ProjectTrendDTO
    public static class ProjectTrendDTO {
        private String month;
        private int projectCount;

        // Default constructor
        public ProjectTrendDTO() {
        }

        // Parameterized constructor
        public ProjectTrendDTO(String month, int projectCount) {
            this.month = month;
            this.projectCount = projectCount;
        }

        // Getters and Setters
        public String getMonth() {
            return month;
        }

        public void setMonth(String month) {
            this.month = month;
        }

        public int getProjectCount() {
            return projectCount;
        }

        public void setProjectCount(int projectCount) {
            this.projectCount = projectCount;
        }
    }

    // Inner static class: EstimationAccuracyDTO
    public static class EstimationAccuracyDTO {
        private String projectName;
        private double estimatedTime;
        private double actualTime;
        private double accuracy;

        // Default constructor
        public EstimationAccuracyDTO() {
        }

        // Parameterized constructor
        public EstimationAccuracyDTO(String projectName, double estimatedTime,
                                     double actualTime, double accuracy) {
            this.projectName = projectName;
            this.estimatedTime = estimatedTime;
            this.actualTime = actualTime;
            this.accuracy = accuracy;
        }

        // Getters and Setters
        public String getProjectName() {
            return projectName;
        }

        public void setProjectName(String projectName) {
            this.projectName = projectName;
        }

        public double getEstimatedTime() {
            return estimatedTime;
        }

        public void setEstimatedTime(double estimatedTime) {
            this.estimatedTime = estimatedTime;
        }

        public double getActualTime() {
            return actualTime;
        }

        public void setActualTime(double actualTime) {
            this.actualTime = actualTime;
        }

        public double getAccuracy() {
            return accuracy;
        }

        public void setAccuracy(double accuracy) {
            this.accuracy = accuracy;
        }
    }
}
