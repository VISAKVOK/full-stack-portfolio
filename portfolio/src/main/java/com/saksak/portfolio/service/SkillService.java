package com.saksak.portfolio.service;

import com.saksak.portfolio.dto.SkillRequest;
import com.saksak.portfolio.dto.SkillResponse;

import java.util.List;

public interface SkillService {

    List<SkillResponse> getAllSkill();
    SkillResponse postSkill(SkillRequest request);

}
