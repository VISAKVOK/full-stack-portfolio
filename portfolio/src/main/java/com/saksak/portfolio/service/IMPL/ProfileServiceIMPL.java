package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.dto.ProfileRequest;
import com.saksak.portfolio.dto.ProfileResponse;
import com.saksak.portfolio.entity.Profile;
import com.saksak.portfolio.exception.ResourceNotFoundException;
import com.saksak.portfolio.mapping.ProfileMapper;
import com.saksak.portfolio.repository.ProfileRepository;
import com.saksak.portfolio.service.ProfileService;
import com.saksak.portfolio.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;

@Service
@RequiredArgsConstructor

public class ProfileServiceIMPL implements ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;
    private final StorageService storageService;

    @Override
    public ProfileResponse getProfileById(Long profileId) {

        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found!"));

        return profileMapper.toResponse(profile) ;
    }

    @Override
    public ProfileResponse postProfile(ProfileRequest request) {

        Profile profile = profileMapper.toEntity(request);
        Profile savedProfile = profileRepository.save(profile);

        return profileMapper.toResponse(savedProfile);
    }

    @Override
    public ProfileResponse updateProfile(Long profileId, ProfileRequest request) {

        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile NOT FOUND!"));

        Profile mapProfile = profileMapper.toEntity(request, profile);

        Profile savedProfile = profileRepository.save(mapProfile);

        return profileMapper.toResponse(savedProfile);
    }

    @Override
    public String uploadProfileImage(Long profileId, MultipartFile file) throws IOException {

        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile NOT FOUND!"));

        //Get old images
        String oldKey = profile.getProfileURL();

        // upload new images
        String newKey = storageService.uploadImage(file, "profiles/" + profileId);

        // saved images
        profileRepository.saveAndFlush(profile);

        // remove old image after db save new images

        if (oldKey != null){
            storageService.delete(oldKey);
        }

        return storageService.getImageUrl(newKey);
    }
}
