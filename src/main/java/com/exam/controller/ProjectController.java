package com.exam.controller;

import com.exam.model.Project;
import com.exam.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping
    public String list(
            @RequestParam(value = "keyword", defaultValue = "") String keyword,
            @RequestParam(value = "sortField", defaultValue = "projectName") String sortField,
            @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir,
            Model model) {

        model.addAttribute("projects", projectService.getFilteredAndSortedProjects(keyword, sortField, sortDir));
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc"); // Đảo chiều Sort

        return "projects/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("project", new Project());
        return "projects/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Project project = projectService.getById(id);
        if (project != null) {
            model.addAttribute("project", project);
            return "projects/form";
        }
        return "redirect:/projects";
    }

    @PostMapping("/save")
    public String saveProject(@Valid @ModelAttribute("project") Project project, BindingResult result) {
        if (project.getStartDate() != null && project.getEndDate() != null) {
            if (project.getEndDate().isBefore(project.getStartDate())) {
                result.rejectValue("endDate", "error.endDate", "Ngày kết thúc phải lớn hơn hoặc bằng ngày bắt đầu");
            }
        }

        if (result.hasErrors()) {
            return "projects/form";
        }

        projectService.save(project);
        return "redirect:/projects";
    }

    @GetMapping("/delete/{id}")
    public String deleteProject(@PathVariable("id") Long id) {
        projectService.delete(id);
        return "redirect:/projects";
    }
}