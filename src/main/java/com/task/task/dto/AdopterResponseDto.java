package com.task.task.dto;

import lombok.Data;

@Data
public class AdopterResponseDto {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
}
