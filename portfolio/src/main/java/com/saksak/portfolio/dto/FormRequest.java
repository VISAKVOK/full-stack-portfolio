package com.saksak.portfolio.dto;

public record FormRequest(

        String name,
        String emailAddress,
        String subject,
        String message
) {
}
