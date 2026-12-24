package com.saksak.portfolio.dto;

import java.time.LocalDate;

public record JourneyCardResponse(

        Long id,
        String name,
        String description,
        String date
) {
}
