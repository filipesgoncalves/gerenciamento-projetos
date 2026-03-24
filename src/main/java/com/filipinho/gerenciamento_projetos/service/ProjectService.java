package com.filipinho.gerenciamento_projetos.service;

import com.filipinho.gerenciamento_projetos.entity.ProjectEntity;
import com.filipinho.gerenciamento_projetos.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    public ProjectEntity save(ProjectEntity entity) {
        return projectRepository.save(entity);
    }

    public List<ProjectEntity> listAll() {
        return projectRepository.findAll();
    }

    public Optional<ProjectEntity> findById(Long id) {
        return projectRepository.findById(id);
    }

    public void delete(Long id) {
        projectRepository.deleteById(id);
    }

    public ProjectEntity update(Long id, ProjectEntity projectEntity) {
        ProjectEntity project = projectRepository.findById(id).get();
        project.setNome(projectEntity.getNome());
        project.setStartDate(projectEntity.getStartDate());
        project.setEndDate(projectEntity.getEndDate());
        return projectRepository.save(project);
    }


}