package com.saksak.portfolio.service;

import com.saksak.portfolio.dto.ProfileRequest;
import com.saksak.portfolio.dto.ProfileResponse;
import com.saksak.portfolio.entity.Profile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProfileService {

    ProfileResponse getProfileById(Long profileId);
    ProfileResponse postProfile(ProfileRequest request);
    ProfileResponse updateProfile(Long profileId, ProfileRequest request);
    String uploadProfileImage(Long profileId,  MultipartFile file) throws IOException;

}
