package com.saksak.portfolio.dto;

import java.util.List;

public record ProjectResponse(

        Long id,
        String imageURL,
        String projectName,
        String description,
        List<String>teachStack,
        String githubURL
) {
}
