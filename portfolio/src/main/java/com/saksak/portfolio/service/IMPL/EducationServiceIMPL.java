package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.controller.EducationService;
import com.saksak.portfolio.dto.EducationRequest;
import com.saksak.portfolio.dto.EducationResponse;
import com.saksak.portfolio.entity.Education;
import com.saksak.portfolio.mapping.EducationMapper;
import com.saksak.portfolio.repository.EducationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class EducationServiceIMPL implements EducationService {

    private final EducationRepository educationRepository;
    private final EducationMapper educationMapper;

    @Override
    public List<EducationResponse> getAllEducation() {

        return educationRepository
                .findAll()
                .stream()
                .map(educationMapper::toResponse)
                .toList();
    }

    @Override
    public EducationResponse createdEducation(EducationRequest request) {

        Education education = educationMapper.toEntity(request);

        Education savedEducation = educationRepository.save(education);

        return educationMapper.toResponse(savedEducation);
    }
}
