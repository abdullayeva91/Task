package com.task.task.dto;

import com.task.task.enums.Status;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdoptionResponseDto {
    private Long id;
    private LocalDateTime requestDate;

    @Enumerated(EnumType.STRING)
    private Status status;
}
