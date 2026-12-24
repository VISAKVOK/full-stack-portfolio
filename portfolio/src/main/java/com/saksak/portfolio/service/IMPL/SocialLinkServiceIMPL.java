package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.dto.SocialLinkRequest;
import com.saksak.portfolio.dto.SocialLinkResponse;
import com.saksak.portfolio.entity.SocialLink;
import com.saksak.portfolio.exception.ResourceNotFoundException;
import com.saksak.portfolio.mapping.SocialLinkMapper;
import com.saksak.portfolio.repository.SocialLinkRepository;
import com.saksak.portfolio.service.SocialLinkService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class SocialLinkServiceIMPL implements SocialLinkService {

    private final SocialLinkRepository socialLinkRepository;
    private final SocialLinkMapper socialLinkMapper;

    @Override
    public SocialLinkResponse getSocialLinkById(Long socialLinkId) {

        SocialLink socialLink = socialLinkRepository.findById(socialLinkId)
                .orElseThrow(() -> new ResourceNotFoundException("Link NOT FOUND!"));

        return socialLinkMapper.toResponse(socialLink);
    }

    @Override
    public SocialLinkResponse postSocialLink(SocialLinkRequest request) {

        SocialLink socialLink = socialLinkMapper.toEntity(request);

        SocialLink savedLink = socialLinkRepository.save(socialLink);

        return socialLinkMapper.toResponse(savedLink);
    }
}
