package com.saksak.portfolio.dto;

import java.util.List;

public record ProjectResponse(

        String imageURL,
        String typesOfProject,
        String projectName,
        String description,
        List<String>teachStack,
        String githubURL,
        String liveDemo
) {
}
