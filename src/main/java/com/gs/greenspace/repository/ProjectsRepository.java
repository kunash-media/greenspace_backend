package com.gs.greenspace.repository;

import com.gs.greenspace.entity.ProjectsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectsRepository extends JpaRepository<ProjectsEntity, Long> {

    // Find all projects by category (e.g., "commercial", "interior", "industrial")
    List<ProjectsEntity> findByCategory(String category);

    // Find all projects by name containing keyword (case-insensitive)
    List<ProjectsEntity> findByNameContainingIgnoreCase(String keyword);
}
