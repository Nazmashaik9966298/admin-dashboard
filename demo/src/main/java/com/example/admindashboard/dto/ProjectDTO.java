package com.example.admindashboard.dto;

import com.example.admindashboard.Model.Project;  // Fixed: lowercase 'model'
import java.math.BigDecimal;
import java.time.LocalDate;

public class ProjectDTO {
    private Long id;
    private String name;
    private String description;
    private Project.ProjectType type;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal budget;
    private BigDecimal revenue;
    private Project.ProjectStatus status;

    // Default constructor
    public ProjectDTO() {
    }

    // Parameterized constructor
    public ProjectDTO(Long id, String name, String description, Project.ProjectType type,
                      LocalDate startDate, LocalDate endDate, BigDecimal budget,
                      BigDecimal revenue, Project.ProjectStatus status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.revenue = revenue;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Project.ProjectType getType() {
        return type;
    }

    public void setType(Project.ProjectType type) {
        this.type = type;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    public BigDecimal getRevenue() {
        return revenue;
    }

    public void setRevenue(BigDecimal revenue) {
        this.revenue = revenue;
    }

    public Project.ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(Project.ProjectStatus status) {
        this.status = status;
    }

    public static ProjectDTO fromEntity(Project project) {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(project.getId());
        dto.setName(project.getName());
        dto.setDescription(project.getDescription());
        dto.setType(project.getType());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        dto.setBudget(project.getBudget());
        dto.setRevenue(project.getRevenue());
        dto.setStatus(project.getStatus());
        return dto;
    }
}
