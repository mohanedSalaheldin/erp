package com.llt.erp.service;

import java.util.List;

import com.llt.erp.model.dto.EmployeeRequestDto;
import com.llt.erp.model.dto.EmployeeResponseDto;

public interface EmployeeService {
    EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto);

    List<EmployeeResponseDto> getAllEmployees();

    EmployeeResponseDto getEmployeeByID(Long id);

    void deleteEmplyee(Long id);

}
