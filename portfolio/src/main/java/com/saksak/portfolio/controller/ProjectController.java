package com.saksak.portfolio.controller;

import com.saksak.portfolio.dto.ProjectRequest;
import com.saksak.portfolio.dto.ProjectResponse;
import com.saksak.portfolio.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RequestMapping("/api/v1/project")
@RestController
@RequiredArgsConstructor
@Tag(name = "Project")
public class ProjectController {

    private final ProjectService projectService;

    @Operation(summary = "Get all project")
    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProject(){

        return ResponseEntity.ok(projectService.getAllProject());
    }

    @Operation(summary = "Post Project")
    @PostMapping()
    public ResponseEntity<ProjectResponse> postProject(@RequestBody ProjectRequest request){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(projectService.postProject(request));
    }

    @PostMapping(value = "/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Post project images")
    public ResponseEntity<Map<String, String>> uploadProjectImage (
            @PathVariable Long id, @RequestParam("file")MultipartFile file) throws IOException {

        String imagesUrl = projectService.uploadProjectImage(id, file);
        return ResponseEntity.ok(Map.of("imageURL", imagesUrl));
    }

}
