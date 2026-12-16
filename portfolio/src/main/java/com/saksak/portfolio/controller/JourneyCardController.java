package com.saksak.portfolio.controller;

import com.saksak.portfolio.dto.JourneyCardRequest;
import com.saksak.portfolio.dto.JourneyCardResponse;
import com.saksak.portfolio.dto.PageResponse;
import com.saksak.portfolio.service.JourneyCardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/api/v1/journey-card")
@RestController
@RequiredArgsConstructor
@Tag(name = "Journey Cards")

public class JourneyCardController {

    private final JourneyCardService journeyCardService;

    @Operation(summary = "Get all Journey Cards")
    @GetMapping
    public ResponseEntity<PageResponse<JourneyCardResponse>> getAllJourneyCard(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "0") String sort

    ){
        return ResponseEntity.ok(journeyCardService.getAllJourneyCard(page, size, sort));
    }

    @Operation(summary = "Post Journey Card")
    @PostMapping
    public ResponseEntity<JourneyCardResponse> postJourneyCard(@RequestBody JourneyCardRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(journeyCardService.postJourneyCard(request));
    }

}
