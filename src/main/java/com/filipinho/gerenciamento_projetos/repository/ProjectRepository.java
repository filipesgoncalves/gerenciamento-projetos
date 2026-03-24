package com.filipinho.gerenciamento_projetos.repository;

import com.filipinho.gerenciamento_projetos.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ProjectEntity, Long> {

}
