package com.nexDew.CRUD.controller;

import com.nexDew.CRUD.entity.EmployeeEntity;
import com.nexDew.CRUD.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;


    //===========================================================================
    // 1. Create Employee
    @PostMapping("/create")
    public EmployeeEntity createEmployee(@RequestBody EmployeeEntity employee) {
        return employeeService.createEmployee(employee);
    }
    //===========================================================================
    // 2. Get Employee by ID
    @GetMapping("/{employeeId}")
    public EmployeeEntity getEmployeeById(@PathVariable Long employeeId) {
        return employeeService.getEmployeeById(employeeId); // Placeholder for actual implementation
    }
    //===========================================================================
    // 3. Update Employee
    @PutMapping("/update/{employeeId}")
    public EmployeeEntity updateEmployee(@PathVariable Long employeeId,@RequestBody EmployeeEntity employeeEntity){
        return employeeService.updateEmployee(employeeId,employeeEntity);
    }
    //===========================================================================
    // 4. Delete Employee
    @DeleteMapping("/delete/{employeeId}")
    public String deleteEmployee(@PathVariable Long employeeId){
        boolean isDeleted = employeeService.deleteEmployee(employeeId);
        return isDeleted ? "Employee Deleted Successfully" : "Employee Deletion Failed";
    }

    //===========================================================================
    // 5. Get All Employees
    @GetMapping("/getAll")
    public List<EmployeeEntity> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    //===========================================================================
    // 6.Get Employee By Name

    //===========================================================================
    // 7.Get All Employee By Role

    //===========================================================================
    // 8.Total Number of Employees By Role


}
