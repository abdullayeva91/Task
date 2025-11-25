package com.task.task.dto;

import com.task.task.enums.Status;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdoptionRequestDto {
    @NotNull(message = "The request date (requestDate) cannot be null.")
    @PastOrPresent(message = "The request date must be today or a past date.")
    private LocalDateTime requestDate;


    @NotNull(message = "The request status cannot be null.")
    @Enumerated(EnumType.STRING)
    private Status status;
}
