package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.dto.FormRequest;
import com.saksak.portfolio.dto.FormResponse;
import com.saksak.portfolio.entity.Form;
import com.saksak.portfolio.mapping.FormMapper;
import com.saksak.portfolio.repository.FormRepository;
import com.saksak.portfolio.service.FormService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class FormServiceIMPL implements FormService {

    private final FormRepository formRepository;
    private final FormMapper formMapper;

    @Override
    public FormResponse postInformation(FormRequest request) {


//        System.out.println("Name: " + request.name());
//        System.out.println("Email: " + request.emailAddress());
//        System.out.println("Subject: " + request.subject());
//        System.out.println("Message: " + request.message());

        Form form = formMapper.toEntity(request);
        Form savedForm = formRepository.save(form);

        return formMapper.toResponse(savedForm) ;
    }

    @Override
    public List<FormResponse> getAllInformation(){

       return formRepository
               .findAll()
               .stream()
               .map(formMapper::toResponse)
               .toList();

    }
}
