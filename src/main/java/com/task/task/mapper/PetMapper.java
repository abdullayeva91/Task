package com.task.task.mapper;

import com.task.task.dto.PetRequestDto;
import com.task.task.dto.PetResponseDto;
import com.task.task.model.Pet;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PetMapper {
   Pet toEntity (PetRequestDto petDto);
   PetResponseDto toDto (Pet pet);

}
