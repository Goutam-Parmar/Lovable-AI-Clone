package com.goutam.project.Lovable_AI_Clone.Service;

import com.goutam.project.Lovable_AI_Clone.dto.Project.FileConetentResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long projectId, Long userId);

    FileConetentResponse getFileContent(Long projectId, Long userId, String path);
}
