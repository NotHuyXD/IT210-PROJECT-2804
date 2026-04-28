package com.exam.repository;

import com.exam.model.Project;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProjectRepository {
    private final List<Project> projects = new ArrayList<>();
    private Long idCounter = 1L;

    public ProjectRepository() {
        for (int i = 1; i <= 12; i++) {
            Project p = new Project();
            p.setId(idCounter++);
            p.setProjectName("Dự án Hệ thống " + i);
            p.setClient(i % 2 == 0 ? "FPT" : "Viettel");
            p.setStartDate(LocalDate.now().minusDays(10));
            p.setEndDate(LocalDate.now().plusDays(30));
            p.setBudget(50000000.0 + (i * 1000000));
            p.setStatus(i % 3 == 0 ? "Hoàn thành" : "Đang thực hiện");
            projects.add(p);
        }
    }

    public List<Project> findAll() { return projects; }

    public Project findById(Long id) {
        return projects.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    public void save(Project project) {
        if (project.getId() == null) {
            project.setId(idCounter++);
            projects.add(project);
        } else {
            Project existing = findById(project.getId());
            if (existing != null) {
                existing.setProjectName(project.getProjectName());
                existing.setClient(project.getClient());
                existing.setStartDate(project.getStartDate());
                existing.setEndDate(project.getEndDate());
                existing.setBudget(project.getBudget());
                existing.setStatus(project.getStatus());
            }
        }
    }

    public void delete(Long id) {
        projects.removeIf(p -> p.getId().equals(id));
    }
}