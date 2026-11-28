package com.llt.erp.model.dto;

public record EmployeeRequestDto(
        String fullName,
        String email,
        String jobTitle,
        Double salary) {
}
