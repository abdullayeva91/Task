package com.task.task.dto;

import com.task.task.enums.Species;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class PetResponseDto {
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private Species species;
    private int age;
    private boolean vaccinated;
    private boolean available;
}
