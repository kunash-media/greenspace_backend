package com.gs.greenspace.service.serviceImpl;
import com.gs.greenspace.dto.request.ProjectRequestDto;
import com.gs.greenspace.dto.response.ProjectResponseDto;
import com.gs.greenspace.entity.ProjectsEntity;
import com.gs.greenspace.repository.ProjectsRepository;
import com.gs.greenspace.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectsRepository projectsRepository;

    // Constructor injection — no Lombok
    public ProjectServiceImpl(ProjectsRepository projectsRepository) {
        this.projectsRepository = projectsRepository;
    }

    // -----------------------------------------------------------------------
    // Helper: Convert MultipartFile to byte[] safely (returns null if empty)
    // -----------------------------------------------------------------------
    private byte[] toBytes(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }
        return file.getBytes();
    }

    // -----------------------------------------------------------------------
    // Helper: Convert byte[] to Base64 string (returns null if byte[] is null)
    // -----------------------------------------------------------------------
    private String toBase64(byte[] imageBytes) {
        if (imageBytes == null || imageBytes.length == 0) {
            return null;
        }
        return Base64.getEncoder().encodeToString(imageBytes);
    }

    // -----------------------------------------------------------------------
    // Helper: Map entity → response DTO
    // -----------------------------------------------------------------------
    private ProjectResponseDto mapToResponseDto(ProjectsEntity entity) {
        ProjectResponseDto dto = new ProjectResponseDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setSub(entity.getSub());
        dto.setCategory(entity.getCategory());
        dto.setMainImage(entity.getMainImage()  != null ? "/api/projects/" + entity.getId() + "/image/main" : null);
        dto.setSubImage1(entity.getSubImage1() != null ? "/api/projects/" + entity.getId() + "/image/sub1" : null);
        dto.setSubImage2(entity.getSubImage2() != null ? "/api/projects/" + entity.getId() + "/image/sub2" : null);
        dto.setSubImage3(entity.getSubImage3() != null ? "/api/projects/" + entity.getId() + "/image/sub3" : null);
        dto.setSubImage4(entity.getSubImage4() != null ? "/api/projects/" + entity.getId() + "/image/sub4" : null);
        dto.setSubImage5(entity.getSubImage5() != null ? "/api/projects/" + entity.getId() + "/image/sub5" : null);
        return dto;
    }
    // -----------------------------------------------------------------------
    // CREATE
    // -----------------------------------------------------------------------
    @Override
    public ProjectResponseDto createProject(ProjectRequestDto requestDto) throws IOException {

        ProjectsEntity entity = new ProjectsEntity();

        entity.setName(requestDto.getName());
        entity.setSub(requestDto.getSub());
        entity.setCategory(requestDto.getCategory());
        entity.setMainImage(toBytes(requestDto.getMainImage()));
        entity.setSubImage1(toBytes(requestDto.getSubImage1()));
        entity.setSubImage2(toBytes(requestDto.getSubImage2()));
        entity.setSubImage3(toBytes(requestDto.getSubImage3()));
        entity.setSubImage4(toBytes(requestDto.getSubImage4()));
        entity.setSubImage5(toBytes(requestDto.getSubImage5()));

        ProjectsEntity saved = projectsRepository.save(entity);
        return mapToResponseDto(saved);
    }

    // -----------------------------------------------------------------------
    // GET ALL
    // -----------------------------------------------------------------------
    @Override
    public List<ProjectResponseDto> getAllProjects() {

        List<ProjectsEntity> entities = projectsRepository.findAll();
        List<ProjectResponseDto> responseDtos = new ArrayList<>();

        for (ProjectsEntity entity : entities) {
            responseDtos.add(mapToResponseDto(entity));
        }

        return responseDtos;
    }

    // -----------------------------------------------------------------------
    // GET BY ID
    // -----------------------------------------------------------------------
    @Override
    public ProjectResponseDto getProjectById(Long id) {

        ProjectsEntity entity = projectsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found with id: " + id));

        return mapToResponseDto(entity);
    }

    // -----------------------------------------------------------------------
    // GET BY CATEGORY
    // -----------------------------------------------------------------------
    @Override
    public List<ProjectResponseDto> getProjectsByCategory(String category) {

        List<ProjectsEntity> entities = projectsRepository.findByCategory(category);
        List<ProjectResponseDto> responseDtos = new ArrayList<>();

        for (ProjectsEntity entity : entities) {
            responseDtos.add(mapToResponseDto(entity));
        }

        return responseDtos;
    }

    // -----------------------------------------------------------------------
    // FULL UPDATE (PUT) — all fields replaced
    // -----------------------------------------------------------------------
    @Override
    public ProjectResponseDto updateProject(Long id, ProjectRequestDto requestDto) throws IOException {

        ProjectsEntity entity = projectsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found with id: " + id));

        entity.setName(requestDto.getName());
        entity.setSub(requestDto.getSub());
        entity.setCategory(requestDto.getCategory());
        entity.setMainImage(toBytes(requestDto.getMainImage()));
        entity.setSubImage1(toBytes(requestDto.getSubImage1()));
        entity.setSubImage2(toBytes(requestDto.getSubImage2()));
        entity.setSubImage3(toBytes(requestDto.getSubImage3()));
        entity.setSubImage4(toBytes(requestDto.getSubImage4()));
        entity.setSubImage5(toBytes(requestDto.getSubImage5()));

        ProjectsEntity updated = projectsRepository.save(entity);
        return mapToResponseDto(updated);
    }

    // -----------------------------------------------------------------------
    // PARTIAL UPDATE (PATCH) — only provided fields/images are overwritten
    // Fields/images left null or empty in the request are kept unchanged
    // -----------------------------------------------------------------------
    @Override
    public ProjectResponseDto patchProject(Long id, ProjectRequestDto requestDto) throws IOException {

        ProjectsEntity entity = projectsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found with id: " + id));

        // Patch text fields only if provided
        if (requestDto.getName() != null && !requestDto.getName().isBlank()) {
            entity.setName(requestDto.getName());
        }

        if (requestDto.getSub() != null && !requestDto.getSub().isBlank()) {
            entity.setSub(requestDto.getSub());
        }

        if (requestDto.getCategory() != null && !requestDto.getCategory().isBlank()) {
            entity.setCategory(requestDto.getCategory());
        }

        // Patch images only if a new file is actually uploaded
        if (requestDto.getMainImage() != null && !requestDto.getMainImage().isEmpty()) {
            entity.setMainImage(requestDto.getMainImage().getBytes());
        }

        if (requestDto.getSubImage1() != null && !requestDto.getSubImage1().isEmpty()) {
            entity.setSubImage1(requestDto.getSubImage1().getBytes());
        }

        if (requestDto.getSubImage2() != null && !requestDto.getSubImage2().isEmpty()) {
            entity.setSubImage2(requestDto.getSubImage2().getBytes());
        }

        if (requestDto.getSubImage3() != null && !requestDto.getSubImage3().isEmpty()) {
            entity.setSubImage3(requestDto.getSubImage3().getBytes());
        }

        if (requestDto.getSubImage4() != null && !requestDto.getSubImage4().isEmpty()) {
            entity.setSubImage4(requestDto.getSubImage4().getBytes());
        }

        if (requestDto.getSubImage5() != null && !requestDto.getSubImage5().isEmpty()) {
            entity.setSubImage5(requestDto.getSubImage5().getBytes());
        }

        ProjectsEntity patched = projectsRepository.save(entity);
        return mapToResponseDto(patched);
    }

    // -----------------------------------------------------------------------
    // DELETE
    // -----------------------------------------------------------------------
    @Override
    public void deleteProject(Long id) {

        ProjectsEntity entity = projectsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found with id: " + id));

        projectsRepository.delete(entity);
    }

    @Override
    public byte[] getProjectImage(Long id, String slot) {
        ProjectsEntity entity = projectsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found with id: " + id));

        return switch (slot) {
            case "main" -> entity.getMainImage();
            case "sub1" -> entity.getSubImage1();
            case "sub2" -> entity.getSubImage2();
            case "sub3" -> entity.getSubImage3();
            case "sub4" -> entity.getSubImage4();
            case "sub5" -> entity.getSubImage5();
            default     -> null;
        };
    }
}
