package com.lovable.clone.com.service;

import com.lovable.clone.com.dto.project.ProjectRequest;
import com.lovable.clone.com.dto.project.ProjectResponse;
import com.lovable.clone.com.dto.project.ProjectSummaryResponse;

import java.net.URI;
import java.util.List;

public interface ProjectService {

    ProjectResponse createProject(ProjectRequest request);

    List<ProjectSummaryResponse> getUserProjects(Long userId);

    ProjectResponse getUserProjectById(Long userId, Long projectId);


    ProjectService updateProject(Long userId, Long projectId, ProjectRequest request);

    void softDelete(Long userId, Long projectId);
}
