package com.saksak.portfolio.controller;

import com.saksak.portfolio.dto.SocialLinkRequest;
import com.saksak.portfolio.dto.SocialLinkResponse;
import com.saksak.portfolio.service.SocialLinkService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/social-links")
@RestController
@RequiredArgsConstructor
@Tag(name = "Social link")

public class SocialLinkController {

    private final SocialLinkService socialLinkService;

    @Operation(summary = "Get All link")
    @GetMapping()
    public ResponseEntity<List<SocialLinkResponse>> getAllSocialLink(){

        return ResponseEntity.ok(socialLinkService.getAllSocialLink());
    }

    @Operation(summary = "Post social link")
    @PostMapping()
    public ResponseEntity<SocialLinkResponse> postSocialLink (@RequestBody SocialLinkRequest request){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(socialLinkService.postSocialLink(request));
    }
}
