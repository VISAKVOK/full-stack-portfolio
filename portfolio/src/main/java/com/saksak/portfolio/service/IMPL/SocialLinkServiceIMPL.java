package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.dto.SocialLinkRequest;
import com.saksak.portfolio.dto.SocialLinkResponse;
import com.saksak.portfolio.entity.SocialLink;
import com.saksak.portfolio.mapping.SocialLinkMapper;
import com.saksak.portfolio.repository.SocialLinkRepository;
import com.saksak.portfolio.service.SocialLinkService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class SocialLinkServiceIMPL implements SocialLinkService {

    private final SocialLinkRepository socialLinkRepository;
    private final SocialLinkMapper socialLinkMapper;

    @Override
    public List<SocialLinkResponse> getAllSocialLink() {

        return socialLinkRepository
                .findAll()
                .stream()
                .map(socialLinkMapper::toResponse)
                .toList();
    }

    @Override
    public SocialLinkResponse postSocialLink(SocialLinkRequest request) {

        SocialLink socialLink = socialLinkMapper.toEntity(request);

        SocialLink savedLink = socialLinkRepository.save(socialLink);

        return socialLinkMapper.toResponse(savedLink);
    }
}
