package com.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDto {


    private Long id;


    @NotBlank(message = "Name is mandatory")
    private String name;


    @Email(message = "Invalid email")
    @NotBlank(message = "Email is mandatory")
    private String email;


    @NotNull(message = "Department id required")
    private Long departmentId;

    private String department;


    public EmployeeDto() {
    }


// getters and setters


    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public Long getDepartmentId() {
        return departmentId;
    }


    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}