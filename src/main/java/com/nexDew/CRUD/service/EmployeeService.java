package com.nexDew.CRUD.service;

import com.nexDew.CRUD.entity.EmployeeEntity;

import java.util.List;

public interface EmployeeService {
    EmployeeEntity createEmployee(EmployeeEntity employee);

    EmployeeEntity getEmployeeById(Long employeeId);

    List<EmployeeEntity> getAllEmployees();

    EmployeeEntity updateEmployee(Long employeeId, EmployeeEntity employeeEntity);

    boolean deleteEmployee(Long employeeId);
}
