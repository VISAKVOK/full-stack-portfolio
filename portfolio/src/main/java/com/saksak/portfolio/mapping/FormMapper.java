package com.saksak.portfolio.mapping;

import com.saksak.portfolio.dto.FormRequest;
import com.saksak.portfolio.dto.FormResponse;
import com.saksak.portfolio.entity.Form;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FormMapper {

    FormResponse toResponse(Form form);
    Form toEntity(FormRequest request);

}
