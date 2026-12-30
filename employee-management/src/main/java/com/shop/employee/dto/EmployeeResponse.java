package com.shop.employee.dto;

import com.shop.employee.model.Employee;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeResponse(Long id, String employeeCode, String fullName, String email,
                               String department, String designation, LocalDate joiningDate,
                               BigDecimal salary, Boolean active) {
    public static EmployeeResponse from(Employee e) {
        return new EmployeeResponse(e.getId(), e.getEmployeeCode(), e.getFullName(), e.getEmail(),
                e.getDepartment(), e.getDesignation(), e.getJoiningDate(), e.getSalary(), e.getActive());
    }
}
