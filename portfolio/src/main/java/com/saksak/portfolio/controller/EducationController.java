package com.saksak.portfolio.controller;

import com.saksak.portfolio.dto.EducationRequest;
import com.saksak.portfolio.dto.EducationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/education")
@RequiredArgsConstructor

public class EducationController {

    private final EducationService educationService;

    @GetMapping
    public ResponseEntity<List<EducationResponse>> getEducation() {

        return ResponseEntity.ok(educationService.getAllEducation());
    }

    @PostMapping
    public ResponseEntity<EducationResponse> createdEducation(@RequestBody EducationRequest request){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(educationService.createdEducation(request));
    }

}
