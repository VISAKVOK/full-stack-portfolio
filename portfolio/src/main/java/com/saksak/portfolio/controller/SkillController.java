package com.saksak.portfolio.controller;

import com.saksak.portfolio.dto.SkillRequest;
import com.saksak.portfolio.dto.SkillResponse;
import com.saksak.portfolio.service.SkillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/skill")
@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
@Tag(name = "Technical skills")

public class SkillController {

    private final SkillService skillService;

    @Operation(summary = "Get all skills")
    @GetMapping()
    public ResponseEntity<List<SkillResponse>> getAllSkill(){

        return ResponseEntity.ok(skillService.getAllSkill());
    }

    @Operation(summary = "Post skills")
    @PostMapping()
    public ResponseEntity<SkillResponse> postSkill(@RequestBody SkillRequest request){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(skillService.postSkill(request));
    }

}
