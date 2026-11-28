package com.llt.erp.model.dto;

public record EmployeeResponseDto(
        Long id,
        String fullName,
        String email,
        String jobTitle,
        Double salary) {
}
