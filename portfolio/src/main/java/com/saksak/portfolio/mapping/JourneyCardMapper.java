package com.saksak.portfolio.mapping;

import com.saksak.portfolio.dto.JourneyCardRequest;
import com.saksak.portfolio.dto.JourneyCardResponse;
import com.saksak.portfolio.entity.JourneyCard;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface JourneyCardMapper {

    JourneyCardResponse toResponse(JourneyCard journeyCard);
    JourneyCard toEntity(JourneyCardRequest request);

}
