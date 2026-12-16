package com.saksak.portfolio.service;

import com.saksak.portfolio.dto.SocialLinkRequest;
import com.saksak.portfolio.dto.SocialLinkResponse;

public interface SocialLinkService {

    SocialLinkResponse getSocialLinkById(Long socialLinkId);
    SocialLinkResponse postSocialLink(SocialLinkRequest request);

}
