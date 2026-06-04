package com.gs.greenspace.service;

import com.gs.greenspace.dto.request.ProjectRequestDto;
import com.gs.greenspace.dto.response.ProjectResponseDto;

import java.io.IOException;
import java.util.List;

public interface ProjectService {

    // Create a new project with images
    ProjectResponseDto createProject(ProjectRequestDto requestDto) throws IOException;

    // Get all projects
    List<ProjectResponseDto> getAllProjects();

    // Get a single project by ID
    ProjectResponseDto getProjectById(Long id);

    // Get projects filtered by category
    List<ProjectResponseDto> getProjectsByCategory(String category);

    // Full update (PUT) — replaces all fields
    ProjectResponseDto updateProject(Long id, ProjectRequestDto requestDto) throws IOException;

    // Partial update (PATCH) — updates only provided fields/images
    ProjectResponseDto patchProject(Long id, ProjectRequestDto requestDto) throws IOException;

    // Delete a project by ID
    void deleteProject(Long id);
}