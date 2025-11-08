package com.nexDew.CRUD.entity;

import org.apache.catalina.valves.rewrite.RewriteCond;

public class EmployeeEntity {
    private Long employeeId;
    private String name;
    private String role;

    public EmployeeEntity() {
    }

    public EmployeeEntity(Long employeeId, String name, String role) {
        this.employeeId = employeeId;
        this.name = name;
        this.role = role;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
