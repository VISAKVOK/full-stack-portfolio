package com.saksak.portfolio.dto;

public record SocialLinkRequest(
        String socialName,
        String url,
        String displayText
) {
}
