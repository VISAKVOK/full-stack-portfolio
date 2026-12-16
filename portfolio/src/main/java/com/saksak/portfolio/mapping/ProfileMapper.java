package com.saksak.portfolio.mapping;

import com.saksak.portfolio.dto.ProfileRequest;
import com.saksak.portfolio.dto.ProfileResponse;
import com.saksak.portfolio.entity.Profile;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    ProfileResponse toResponse(Profile profile);
    Profile toEntity(ProfileRequest request);
    Profile toEntity(ProfileRequest request, @MappingTarget Profile profile);

}
