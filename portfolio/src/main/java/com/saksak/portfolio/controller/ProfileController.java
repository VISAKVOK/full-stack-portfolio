package com.saksak.portfolio.controller;

import com.saksak.portfolio.dto.ProfileRequest;
import com.saksak.portfolio.dto.ProfileResponse;
import com.saksak.portfolio.service.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RequestMapping("/api/v1/profile")
@RestController
@RequiredArgsConstructor
@Tag(name = "Form Profile")

public class ProfileController {

    private final ProfileService profileService;

    @Operation(summary = "Get profile by ID")
    @GetMapping("/profileId/{profileId}")
    public ResponseEntity<ProfileResponse> getProfileById(@PathVariable Long profileId){

        return ResponseEntity.ok(profileService.getProfileById(profileId));
    }

    @Operation(summary = "Post profile")
    @PostMapping()
    public ResponseEntity<ProfileResponse> postProfile(@RequestBody ProfileRequest request){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(profileService.postProfile(request));
    }

    @PatchMapping("/profiledId/{profileId}")
    @Operation(summary = "Update profile")
    public ResponseEntity<ProfileResponse> updatedProfile(
            @PathVariable Long profileId,
            @RequestBody ProfileRequest request
            ){

        return ResponseEntity.ok(profileService.updateProfile(profileId, request));
    }


    @PostMapping(value = "/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE )
    public ResponseEntity<Map<String, String>> uploadImage(
            @PathVariable Long id,
            @RequestParam("file")MultipartFile file
            ) throws IOException {

        String imageUrl = profileService.uploadProfileImage(id, file);

        return ResponseEntity.ok(Map.of("ProfileImageUrl", imageUrl));
    }

}
