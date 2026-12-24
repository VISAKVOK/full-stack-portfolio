package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.dto.ProjectRequest;
import com.saksak.portfolio.dto.ProjectResponse;
import com.saksak.portfolio.entity.Project;
import com.saksak.portfolio.mapping.ProjectMapper;
import com.saksak.portfolio.repository.ProjectRepository;
import com.saksak.portfolio.service.ProjectService;
import com.saksak.portfolio.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor

public class ProjectServiceIMPL implements ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;
    private final StorageService storageService;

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

    @Override
    public String uploadProjectImage(Long projectId, MultipartFile file) throws IOException {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project with ID NOT FOUND!"));

        // upload image to Cloudflare
        String imageKey = storageService.uploadImage(file, "Projects/" + projectId);

        // Generate public URL
        String imageUrl = storageService.getImageUrl(imageKey);

        // Automatically save url to db
        project.setImageURL(imageUrl);

        projectRepository.save(project);

        return imageUrl;
    }
}
