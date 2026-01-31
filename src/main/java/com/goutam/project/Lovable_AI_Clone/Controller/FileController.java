package com.goutam.project.Lovable_AI_Clone.Controller;

import com.goutam.project.Lovable_AI_Clone.Service.FileService;
import com.goutam.project.Lovable_AI_Clone.dto.Project.FileConetentResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Project.FileNode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/project/{projectId}/files")
public class FileController {
    private final FileService fileService;

    @GetMapping
    public ResponseEntity<List<FileNode>> getFileTree(@PathVariable Long projectId){
        Long userId =1L;
        return ResponseEntity.ok(fileService.getFileTree(projectId, userId));
    }

    @GetMapping("/{*path}") //source , hooks, AppHooks.jsx
    public ResponseEntity<FileConetentResponse> getFiles (@PathVariable Long projectId, @PathVariable String path){
        Long userId = 1L;
        return ResponseEntity.ok(fileService.getFileContent(projectId , userId , path));
    }
}
