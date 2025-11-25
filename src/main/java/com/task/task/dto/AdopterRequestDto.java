package com.task.task.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AdopterRequestDto {
    @NotBlank(message = "Name cannot be blank")
    private String fullName;
    @NotBlank
    @Email(message = "A valid email address (e.g., user@example.com) is required.")
    private String email;
    @NotBlank(message = "The Phone Number must not be empty.")
    @Pattern(
            regexp = "^[0-9]{9,15}$",
            message = "Phone number must contain 9 to 15 digits.")
    private String phoneNumber;
    @NotBlank(message = "The Address field is mandatory.")
    private String address;
}
