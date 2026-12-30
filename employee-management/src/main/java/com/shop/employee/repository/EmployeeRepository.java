package com.shop.employee.repository;

import com.shop.employee.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmail(String email);
    boolean existsByEmployeeCodeIgnoreCase(String employeeCode);
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmployeeCodeIgnoreCaseAndIdNot(String employeeCode, Long id);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}
