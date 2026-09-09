package com.gs.greenspace.controller;

import com.gs.greenspace.dto.request.ProjectRequestDto;
import com.gs.greenspace.dto.response.ProjectResponseDto;

import com.gs.greenspace.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectsController {

    private final ProjectService projectService;

    // Constructor injection
    public ProjectsController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // -----------------------------------------------------------------------
    // POST /api/projects
    // Creates a new project with multipart form data
    // -----------------------------------------------------------------------
    @PostMapping(value = "/create-project",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProjectResponseDto> createProject(

            @RequestPart("name")       String name,
            @RequestPart("sub")        String sub,
            @RequestPart("category")   String category,

            @RequestPart(value = "mainImage",  required = true)  MultipartFile mainImage,
            @RequestPart(value = "subImage1",  required = false) MultipartFile subImage1,
            @RequestPart(value = "subImage2",  required = false) MultipartFile subImage2,
            @RequestPart(value = "subImage3",  required = false) MultipartFile subImage3,
            @RequestPart(value = "subImage4",  required = false) MultipartFile subImage4,
            @RequestPart(value = "subImage5",  required = false) MultipartFile subImage5

    ) throws IOException {

        ProjectRequestDto requestDto = new ProjectRequestDto();
        requestDto.setName(name);
        requestDto.setSub(sub);
        requestDto.setCategory(category);
        requestDto.setMainImage(mainImage);
        requestDto.setSubImage1(subImage1);
        requestDto.setSubImage2(subImage2);
        requestDto.setSubImage3(subImage3);
        requestDto.setSubImage4(subImage4);
        requestDto.setSubImage5(subImage5);

        ProjectResponseDto response = projectService.createProject(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // -----------------------------------------------------------------------
    // GET /api/projects
    // Returns all projects OR filters by category if ?category= is provided
    // -----------------------------------------------------------------------
    @GetMapping("/get-all-projects")
    public ResponseEntity<List<ProjectResponseDto>> getAllProjects(
            @RequestParam(value = "category", required = false) String category
    ) {
        if (category != null && !category.isBlank()) {
            List<ProjectResponseDto> filtered = projectService.getProjectsByCategory(category);
            return ResponseEntity.ok(filtered);
        }

        List<ProjectResponseDto> all = projectService.getAllProjects();
        return ResponseEntity.ok(all);
    }

    // -----------------------------------------------------------------------
    // GET /api/projects/{id}
    // Returns a single project by ID
    // -----------------------------------------------------------------------
    @GetMapping("/get-project-by-id/{id}")
    public ResponseEntity<ProjectResponseDto> getProjectById(@PathVariable Long id) {

        ProjectResponseDto response = projectService.getProjectById(id);
        return ResponseEntity.ok(response);
    }

    // -----------------------------------------------------------------------
    // PUT /api/projects/{id}
    // Full update — all fields and images are replaced
    // -----------------------------------------------------------------------
    @PutMapping(value = "/update-project/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProjectResponseDto> updateProject(

            @PathVariable Long id,

            @RequestPart("name")       String name,
            @RequestPart("sub")        String sub,
            @RequestPart("category")   String category,

            @RequestPart(value = "mainImage",  required = true)  MultipartFile mainImage,
            @RequestPart(value = "subImage1",  required = false) MultipartFile subImage1,
            @RequestPart(value = "subImage2",  required = false) MultipartFile subImage2,
            @RequestPart(value = "subImage3",  required = false) MultipartFile subImage3,
            @RequestPart(value = "subImage4",  required = false) MultipartFile subImage4,
            @RequestPart(value = "subImage5",  required = false) MultipartFile subImage5

    ) throws IOException {

        ProjectRequestDto requestDto = new ProjectRequestDto();
        requestDto.setName(name);
        requestDto.setSub(sub);
        requestDto.setCategory(category);
        requestDto.setMainImage(mainImage);
        requestDto.setSubImage1(subImage1);
        requestDto.setSubImage2(subImage2);
        requestDto.setSubImage3(subImage3);
        requestDto.setSubImage4(subImage4);
        requestDto.setSubImage5(subImage5);

        ProjectResponseDto response = projectService.updateProject(id, requestDto);
        return ResponseEntity.ok(response);
    }

    // -----------------------------------------------------------------------
    // PATCH /api/projects/{id}
    // Partial update — only send the fields/images you want to change
    // Any field/image NOT sent in the request will remain unchanged in the DB
    // -----------------------------------------------------------------------
    @PatchMapping(value = "/patch-project/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProjectResponseDto> patchProject(

            @PathVariable Long id,

            @RequestPart(value = "name",       required = false) String name,
            @RequestPart(value = "sub",        required = false) String sub,
            @RequestPart(value = "category",   required = false) String category,

            @RequestPart(value = "mainImage",  required = false) MultipartFile mainImage,
            @RequestPart(value = "subImage1",  required = false) MultipartFile subImage1,
            @RequestPart(value = "subImage2",  required = false) MultipartFile subImage2,
            @RequestPart(value = "subImage3",  required = false) MultipartFile subImage3,
            @RequestPart(value = "subImage4",  required = false) MultipartFile subImage4,
            @RequestPart(value = "subImage5",  required = false) MultipartFile subImage5

    ) throws IOException {

        ProjectRequestDto requestDto = new ProjectRequestDto();
        requestDto.setName(name);
        requestDto.setSub(sub);
        requestDto.setCategory(category);
        requestDto.setMainImage(mainImage);
        requestDto.setSubImage1(subImage1);
        requestDto.setSubImage2(subImage2);
        requestDto.setSubImage3(subImage3);
        requestDto.setSubImage4(subImage4);
        requestDto.setSubImage5(subImage5);

        ProjectResponseDto response = projectService.patchProject(id, requestDto);
        return ResponseEntity.ok(response);
    }

    // -----------------------------------------------------------------------
    // DELETE /api/projects/{id}
    // Deletes a project by ID
    // -----------------------------------------------------------------------
    @DeleteMapping("/delete-project/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable Long id) {

        projectService.deleteProject(id);
        return ResponseEntity.ok("Project with id " + id + " deleted successfully.");
    }


    @GetMapping("/{id}/image/{slot}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id, @PathVariable String slot) {
        byte[] imageBytes = projectService.getProjectImage(id, slot);
        if (imageBytes == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imageBytes);
    }
}
