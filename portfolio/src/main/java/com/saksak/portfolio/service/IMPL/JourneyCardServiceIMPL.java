package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.dto.JourneyCardRequest;
import com.saksak.portfolio.dto.JourneyCardResponse;
import com.saksak.portfolio.dto.PageResponse;
import com.saksak.portfolio.entity.JourneyCard;
import com.saksak.portfolio.mapping.JourneyCardMapper;
import com.saksak.portfolio.repository.JourneyCardRepository;
import com.saksak.portfolio.service.JourneyCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class JourneyCardServiceIMPL implements JourneyCardService {

    private final JourneyCardRepository journeyCardRepository;
    private final JourneyCardMapper journeyCardMapper;
    private static final Set<String> SORTABLE = Set.of("name");
    private static final int MAX_SIZE = 50;


    @Override
    public PageResponse<JourneyCardResponse> getAllJourneyCard(int page, int size, String sort) {

        String sortField = SORTABLE.contains(sort) ? sort : "id";
        int maxSize = Math.min(size, MAX_SIZE);

        Pageable pageable = PageRequest.of(page, maxSize, Sort.by(sortField));
        Page<JourneyCard> journeyCardResponse = journeyCardRepository.findAll(pageable);

        List<JourneyCardResponse> content = journeyCardResponse
                .getContent()
                .stream()
                .map(journeyCardMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                journeyCardResponse.getSize(),
                journeyCardResponse.getNumber(),
                journeyCardResponse.getTotalElements(),
                journeyCardResponse.getTotalPages()
        );
    }

    @Override
    public JourneyCardResponse postJourneyCard(JourneyCardRequest request) {

        JourneyCard journeyCard = journeyCardMapper.toEntity(request);
        JourneyCard savedJourneyCard = journeyCardRepository.save(journeyCard);

        return journeyCardMapper.toResponse(savedJourneyCard);
    }

}
