package com.examly.springapp.service;

import com.examly.springapp.model.Project;

import java.util.List;
import java.util.Optional;

public interface ProjectService {

    Project saveProject(Project project);

    List<Project> getAllProjects();

    Optional<Project> getProjectById(Long id);

    Project updateProject(Long id, Project project);

    void deleteProject(Long id);
}