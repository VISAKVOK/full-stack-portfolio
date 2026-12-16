package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.dto.SkillRequest;
import com.saksak.portfolio.dto.SkillResponse;
import com.saksak.portfolio.entity.Skill;
import com.saksak.portfolio.mapping.SkillMapper;
import com.saksak.portfolio.repository.SkillRepository;
import com.saksak.portfolio.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class SkillServiceIMPL implements SkillService {

    private final SkillRepository skillRepository;
    private final SkillMapper skillMapper;

    @Override
    public List<SkillResponse> getAllSkill() {

        return skillRepository
                .findAll()
                .stream()
                .map(skillMapper::toResponse)
                .toList();
    }

    @Override
    public SkillResponse postSkill(SkillRequest request) {

        Skill skill = skillMapper.toEntity(request);

        Skill savedSkill = skillRepository.save(skill);

        return skillMapper.toResponse(savedSkill);
    }
}
