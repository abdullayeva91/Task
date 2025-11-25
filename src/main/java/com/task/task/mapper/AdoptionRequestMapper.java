package com.task.task.mapper;

import com.task.task.dto.AdopterRequestDto;
import com.task.task.dto.AdopterResponseDto;
import com.task.task.dto.AdoptionRequestDto;
import com.task.task.dto.AdoptionResponseDto;
import com.task.task.model.AdoptionRequest;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface AdoptionRequestMapper {
    AdoptionRequest toEntity (AdoptionRequestDto adoptionDto);
    AdoptionResponseDto toDto (AdoptionRequest adoptionRequest);
}
