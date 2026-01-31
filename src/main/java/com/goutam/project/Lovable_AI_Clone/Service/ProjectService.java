package com.goutam.project.Lovable_AI_Clone.Service;

import com.goutam.project.Lovable_AI_Clone.dto.Project.ProjectResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Project.ProjectSummaryResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Project.ProjectRequest;
import com.goutam.project.Lovable_AI_Clone.entity.ProjectMember;

import java.util.List;

public interface ProjectService {
     List<ProjectSummaryResponse> getUserProjects(Long userId);

    ProjectResponse getUserProjectById(Long id, Long userId);

    ProjectResponse createProject(ProjectRequest req, Long userId);

    ProjectResponse updateProject(Long id, ProjectRequest request,Long userId);

    void SoftDelete(Long id, Long userId);

}
