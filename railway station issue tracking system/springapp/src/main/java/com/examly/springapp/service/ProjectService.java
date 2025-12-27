package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Project;
import com.examly.springapp.repository.ProjectRepo;

@Service
public class ProjectService {

    private final ProjectRepo repo;

    public ProjectService(ProjectRepo repo) {
        this.repo = repo;
    }

    public Project addProject(Project project) {
        return repo.save(project);
    }

    public List<Project> getAllProjects() {
        return repo.findAll();
    }

    public Project getProjectById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Project updateProject(Long id, Project project) {
        project.setProjectId(id);
        return repo.save(project);
    }
    public List<Project> getProjectsByStatus(String status) {
    return repo.findByStatus(status);
}

}
