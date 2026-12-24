package com.saksak.portfolio.service;

import com.saksak.portfolio.dto.SocialLinkRequest;
import com.saksak.portfolio.dto.SocialLinkResponse;

import java.util.List;

public interface SocialLinkService {

    List<SocialLinkResponse> getAllSocialLink();
    SocialLinkResponse postSocialLink(SocialLinkRequest request);

}
