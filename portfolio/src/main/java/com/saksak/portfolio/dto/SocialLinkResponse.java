package com.saksak.portfolio.dto;

public record SocialLinkResponse(

        Long socialId,
        String socialName,
        String url,
        String iconName
) {
}
