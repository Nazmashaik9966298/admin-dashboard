package com.example.admindashboard.Controller;

import com.example.admindashboard.dto.ProjectAnalyticsDTO;
import com.example.admindashboard.dto.ProjectDTO;
import com.example.admindashboard.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    private final ProjectService projectService;

    // Constructor injection
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<List<ProjectDTO>> getAllProjects() {
        List<ProjectDTO> projects = projectService.getAllProjects();
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/analytics")
    public ResponseEntity<ProjectAnalyticsDTO> getProjectAnalytics() {
        ProjectAnalyticsDTO analytics = projectService.getProjectAnalytics();
        return ResponseEntity.ok(analytics);
    }

    @GetMapping("/count/active")
    public ResponseEntity<Long> getActiveProjectsCount() {
        Long count = projectService.getActiveProjectsCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/revenue/monthly")
    public ResponseEntity<Double> getMonthlyRevenue() {
        Double revenue = projectService.getMonthlyRevenue();
        return ResponseEntity.ok(revenue);
    }
}
