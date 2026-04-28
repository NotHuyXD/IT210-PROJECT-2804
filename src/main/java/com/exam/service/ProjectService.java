package com.exam.service;

import com.exam.model.Project;
import com.exam.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepository repository;

    public List<Project> getFilteredAndSortedProjects(String keyword, String sortField, String sortDir) {
        List<Project> filteredList = repository.findAll();

        if (keyword != null && !keyword.trim().isEmpty()) {
            String kw = keyword.toLowerCase().trim();
            filteredList = filteredList.stream()
                    .filter(p -> p.getProjectName().toLowerCase().contains(kw) ||
                            p.getClient().toLowerCase().contains(kw))
                    .collect(Collectors.toList());
        }

        // 2. Sắp xếp (Sorting)
        if (sortField != null && !sortField.isEmpty()) {
            Comparator<Project> comparator = switch (sortField) {
                case "startDate" -> Comparator.comparing(Project::getStartDate);
                case "budget" -> Comparator.comparing(Project::getBudget);
                default -> Comparator.comparing(Project::getProjectName);
            };
            if ("desc".equalsIgnoreCase(sortDir)) {
                comparator = comparator.reversed();
            }
            filteredList.sort(comparator);
        }

        return filteredList;
    }

    public void save(Project project) { repository.save(project); }
    public Project getById(Long id) { return repository.findById(id); }
    public void delete(Long id) { repository.delete(id); }
}