package com.llt.erp.model.mapper;

import com.llt.erp.model.dto.EmployeeRequestDto;
import com.llt.erp.model.dto.EmployeeResponseDto;
import com.llt.erp.model.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    @Mapping(target = "id", ignore = true)
    Employee toEntity(EmployeeRequestDto dto);

    EmployeeResponseDto toResponseDto(Employee entity);

    List<EmployeeResponseDto> toResponseDtoList(List<Employee> entities);
}