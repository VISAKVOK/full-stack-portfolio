package com.saksak.portfolio.controller;

import com.saksak.portfolio.dto.EducationRequest;
import com.saksak.portfolio.dto.EducationResponse;

import java.util.List;

public interface EducationService {

    List<EducationResponse> getAllEducation();
    EducationResponse createdEducation(EducationRequest request);

}
