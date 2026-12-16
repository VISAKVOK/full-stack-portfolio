package com.saksak.portfolio.dto;

import java.util.List;

public record ProfileRequest(
        String name,
        String profileURL,
        List<String> roleFocus,
        List<String> skills,
        String education,
        String workModel

) {
}
