package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.dto.ProjectRequest;
import com.saksak.portfolio.dto.ProjectResponse;
import com.saksak.portfolio.entity.Project;
import com.saksak.portfolio.mapping.ProjectMapper;
import com.saksak.portfolio.repository.ProjectRepository;
import com.saksak.portfolio.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ProjectServiceIMPL implements ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    @Override
    public List<ProjectResponse> getAllProject() {

        return projectRepository
                .findAll()
                .stream()
                .map(projectMapper::toResponse)
                .toList();
    }

    @Override
    public ProjectResponse postProject(ProjectRequest request) {

        Project project = projectMapper.toEntity(request);
        Project savedProject = projectRepository.save(project);

        return projectMapper.toResponse(savedProject);
    }
}
