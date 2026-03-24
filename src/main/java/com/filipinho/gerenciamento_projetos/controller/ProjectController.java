package com.filipinho.gerenciamento_projetos.controller;

import com.filipinho.gerenciamento_projetos.entity.ProjectEntity;
import com.filipinho.gerenciamento_projetos.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectEntity> save(@RequestBody ProjectEntity projectEntity){
        ProjectEntity entity = projectService.save(projectEntity);
        return ResponseEntity.ok(entity);
    }

    @GetMapping
    public ResponseEntity<List<ProjectEntity>> findAll(){
        List<ProjectEntity> projectList = projectService.listAll();
        return ResponseEntity.ok(projectList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectEntity> findById(@PathVariable Long id) {
        Optional<ProjectEntity> entity = projectService.findById(id);
        return ResponseEntity.ok(entity.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        projectService.delete(id);
        return ResponseEntity.status(204).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectEntity> update(@PathVariable Long id, @RequestBody ProjectEntity projectEntity){
        ProjectEntity entity = projectService.update(id, projectEntity);
        return ResponseEntity.ok(entity);
    }

}
