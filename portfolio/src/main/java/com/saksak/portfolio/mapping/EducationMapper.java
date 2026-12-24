package com.saksak.portfolio.mapping;

import com.saksak.portfolio.dto.EducationRequest;
import com.saksak.portfolio.dto.EducationResponse;
import com.saksak.portfolio.entity.Education;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface EducationMapper {

    Education toEntity(EducationRequest request);
    EducationResponse toResponse(Education education);

}
