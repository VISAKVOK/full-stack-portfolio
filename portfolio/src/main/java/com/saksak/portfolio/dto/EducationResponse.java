package com.saksak.portfolio.dto;

public record EducationResponse(
        Long id,
        String schoolName,
        String yearStudy,
        String major,
        String description
) {
}
