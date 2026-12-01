package com.llt.erp.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EmployeeRequestDto(
                @NotBlank String fullName,
                @NotBlank @Email String email,
                @NotBlank String jobTitle,
                @NotNull @Positive Double salary) {
}
