package com.gs.greenspace.service;

import com.gs.greenspace.dto.request.ProjectRequestDto;
import com.gs.greenspace.dto.response.ProjectResponseDto;

import java.io.IOException;
import java.util.List;

public interface ProjectService {

    ProjectResponseDto createProject(ProjectRequestDto requestDto) throws IOException;
    List<ProjectResponseDto> getAllProjects();
    ProjectResponseDto getProjectById(Long id);
    List<ProjectResponseDto> getProjectsByCategory(String category);
    ProjectResponseDto updateProject(Long id, ProjectRequestDto requestDto) throws IOException;
    ProjectResponseDto patchProject(Long id, ProjectRequestDto requestDto) throws IOException;
    void deleteProject(Long id);

    byte[] getProjectImage(Long id, String slot);
}
