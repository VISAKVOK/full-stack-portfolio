package com.saksak.portfolio.mapping;

import com.saksak.portfolio.dto.SkillRequest;
import com.saksak.portfolio.dto.SkillResponse;
import com.saksak.portfolio.entity.Skill;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring" )
public interface SkillMapper {

    SkillResponse toResponse(Skill skill);
    Skill toEntity(SkillRequest request);

}
