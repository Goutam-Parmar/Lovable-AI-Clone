package com.goutam.project.Lovable_AI_Clone.Controller;

import com.goutam.project.Lovable_AI_Clone.Service.ProjectService;
import com.goutam.project.Lovable_AI_Clone.dto.Project.ProjectResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Project.ProjectSummaryResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Project.ProjectRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public ResponseEntity<List<ProjectSummaryResponse>> getMyProjects(){
        Long userId = 1L;//Todo : update later with spring Security
      return ResponseEntity.ok(projectService.getUserProjects(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id){
        Long userId=1L;
        return ResponseEntity.ok(projectService.getUserProjectById(id, userId));

    }

    @PostMapping("/")
    public ResponseEntity<ProjectResponse> createProject(@RequestBody ProjectRequest req){
        Long userId = 1L;
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(req, userId));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id, @RequestBody ProjectRequest request) {
        Long userId = 1L;
        return ResponseEntity.ok(projectService.updateProject(id, request, userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProjectResponse> deleteProject(@PathVariable Long id ){
        Long userId = 1L;
        projectService.SoftDelete(id,userId);
        return ResponseEntity.noContent().build();

    }
}
