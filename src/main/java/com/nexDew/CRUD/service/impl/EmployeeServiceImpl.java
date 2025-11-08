package com.nexDew.CRUD.service.impl;

import com.nexDew.CRUD.entity.EmployeeEntity;
import com.nexDew.CRUD.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private List<EmployeeEntity> employees = new ArrayList<>();

    @Override
    public EmployeeEntity createEmployee(EmployeeEntity employee) {
        employees.add(employee);
        return  employee;
    }

    @Override
    public EmployeeEntity getEmployeeById(Long employeeId) {
        EmployeeEntity employeeEntity=employees.stream()
                .filter(e-> e.getEmployeeId()==employeeId)
                .findFirst()
                .orElse(null);
        return employeeEntity;
    }

    @Override
    public List<EmployeeEntity> getAllEmployees() {
        return employees;
    }

    @Override
    public EmployeeEntity updateEmployee(Long employeeId, EmployeeEntity updatedEntity) {
        Optional<EmployeeEntity> employee = employees.stream()
                .filter(e -> e.getEmployeeId() == employeeId)
                .findFirst();
        employee.ifPresent(e-> {
            e.setName(updatedEntity.getName());
            e.setRole(updatedEntity.getRole());
        });
        return employee.orElse(null);

    }

    @Override
    public boolean deleteEmployee(Long employeeId) {
        // return employees.removeIf(e -> e.getEmployeeId() == employeeId);
        int before = employees.size();
        List<EmployeeEntity> employeeEntityList = employees.stream()
                .filter(e -> e.getEmployeeId() != employeeId)
                .collect(Collectors.toList());
        return employeeEntityList.size()<before;

    }
}
