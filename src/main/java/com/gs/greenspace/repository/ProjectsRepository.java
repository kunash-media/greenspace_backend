package com.gs.greenspace.repository;

import com.gs.greenspace.entity.ProjectsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectsRepository extends JpaRepository<ProjectsEntity, Long> {

    List<ProjectsEntity> findByCategory(String category);

    List<ProjectsEntity> findByNameContainingIgnoreCase(String keyword);
}
