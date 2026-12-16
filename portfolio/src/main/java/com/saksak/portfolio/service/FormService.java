package com.saksak.portfolio.service;

import com.saksak.portfolio.dto.FormRequest;
import com.saksak.portfolio.dto.FormResponse;

import java.util.List;

public interface FormService {

    FormResponse postInformation(FormRequest request);
    List<FormResponse> getAllInformation();

}
