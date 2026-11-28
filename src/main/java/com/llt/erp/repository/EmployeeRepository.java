package com.llt.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.llt.erp.model.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByEmail(String email);
}
