package com.saksak.portfolio.service;

import com.saksak.portfolio.dto.ProjectRequest;
import com.saksak.portfolio.dto.ProjectResponse;

import java.util.List;

public interface ProjectService {

    List<ProjectResponse> getAllProject();
    ProjectResponse postProject(ProjectRequest request);

}
