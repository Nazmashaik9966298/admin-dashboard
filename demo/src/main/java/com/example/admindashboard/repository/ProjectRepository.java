package com.example.admindashboard.repository;

import com.example.admindashboard.Model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByStatus(Project.ProjectStatus status);

    @Query("SELECT COUNT(p) FROM Project p WHERE p.status = 'ACTIVE'")
    Long countActiveProjects();

    @Query("SELECT COALESCE(SUM(p.revenue), 0) FROM Project p WHERE MONTH(p.startDate) = MONTH(CURRENT_DATE) AND YEAR(p.startDate) = YEAR(CURRENT_DATE)")
    BigDecimal calculateMonthlyRevenue();

    @Query("SELECT p.type, COUNT(p) FROM Project p GROUP BY p.type")
    List<Object[]> getProjectTypeDistribution();
}
