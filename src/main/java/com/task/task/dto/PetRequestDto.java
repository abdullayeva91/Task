package com.task.task.dto;

import com.task.task.enums.Species;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PetRequestDto {
    @NotBlank(message = "Name cannot be blank")
    private String name;
    @NotBlank
    private Species species;
    @NotNull(message = "Age cannot be null")
    private int age;
    @NotNull(message = "The vaccination status (vaccinated) must be provided (true or false).")
    private boolean vaccinated;
    @NotNull(message = "The availability status (available) must be specified as true or false.")
    private boolean available;
}
