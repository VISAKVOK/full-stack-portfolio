package com.saksak.portfolio.controller;

import com.saksak.portfolio.dto.FormRequest;
import com.saksak.portfolio.dto.FormResponse;
import com.saksak.portfolio.service.FormService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/form")
@RestController
@RequiredArgsConstructor
@Tag(name = "User contact form")

public class FormController {

    private final FormService formService;

    @Operation(summary = "Get All contact Information")
    @GetMapping
    public ResponseEntity<List<FormResponse>> getAllFormInformation(){

        return ResponseEntity.ok(formService.getAllInformation());

    }

    @Operation(summary = "User post contact form")
    @PostMapping()
    public ResponseEntity<FormResponse> postInformation(@RequestBody FormRequest request){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(formService.postInformation(request));

    }

}
