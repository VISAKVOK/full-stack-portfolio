package com.saksak.portfolio.mapping;

import com.saksak.portfolio.dto.SocialLinkRequest;
import com.saksak.portfolio.dto.SocialLinkResponse;
import com.saksak.portfolio.entity.SocialLink;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SocialLinkMapper {

    SocialLinkResponse toResponse(SocialLink socialLink);
    SocialLink toEntity(SocialLinkRequest request);

}
