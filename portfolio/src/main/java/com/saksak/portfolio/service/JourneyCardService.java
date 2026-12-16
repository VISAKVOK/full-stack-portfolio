package com.saksak.portfolio.service;

import com.saksak.portfolio.dto.JourneyCardRequest;
import com.saksak.portfolio.dto.JourneyCardResponse;
import com.saksak.portfolio.dto.PageResponse;


public interface JourneyCardService {

    JourneyCardResponse postJourneyCard(JourneyCardRequest request);
    PageResponse<JourneyCardResponse> getAllJourneyCard(int page, int size, String sort);

}
