package com.llt.erp.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.llt.erp.model.dto.EmployeeRequestDto;
import com.llt.erp.model.dto.EmployeeResponseDto;
import com.llt.erp.model.entity.Employee;
import com.llt.erp.model.mapper.EmployeeMapper;
import com.llt.erp.repository.EmployeeRepository;
import com.llt.erp.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto) {
        if (employeeRepository.existsByEmail(requestDto.email())) {
            throw new RuntimeException("Email already exists: " + requestDto.email());
        }
        Employee employee = employeeMapper.toEntity(requestDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toResponseDto(savedEmployee);
    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employeeMapper.toResponseDtoList(employees);
    }

    @Override
    public EmployeeResponseDto getEmployeeByID(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return employeeMapper.toResponseDto(employee);
    }

    @Override
    public void deleteEmplyee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

}
