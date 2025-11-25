package com.task.task.mapper;

import com.task.task.dto.AdopterRequestDto;
import com.task.task.dto.AdopterResponseDto;
import com.task.task.model.Adopter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AdopterMapper {
    Adopter toEntity (AdopterRequestDto adopterDto);
    AdopterResponseDto toDto (Adopter adopter);
}
