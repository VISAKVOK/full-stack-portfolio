package com.saksak.portfolio.service;

import com.saksak.portfolio.dto.ProjectRequest;
import com.saksak.portfolio.dto.ProjectResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProjectService {

    List<ProjectResponse> getAllProject();
    ProjectResponse postProject(ProjectRequest request);
    String uploadProjectImage(Long projectId, MultipartFile file) throws IOException;
}
