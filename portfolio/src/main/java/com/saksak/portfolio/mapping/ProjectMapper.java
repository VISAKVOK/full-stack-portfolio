package com.saksak.portfolio.mapping;

import com.saksak.portfolio.dto.ProjectRequest;
import com.saksak.portfolio.dto.ProjectResponse;
import com.saksak.portfolio.entity.Project;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toResponse(Project project);
    Project toEntity(ProjectRequest request);

}
