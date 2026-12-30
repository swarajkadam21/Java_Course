package com.shop.employee.service;

import com.shop.employee.dto.EmployeeRequest;
import com.shop.employee.dto.EmployeeResponse;
import com.shop.employee.exception.ConflictException;
import com.shop.employee.exception.ResourceNotFoundException;
import com.shop.employee.model.Employee;
import com.shop.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public EmployeeResponse create(EmployeeRequest req) {
        String code = req.employeeCode().trim();
        String email = req.email().trim().toLowerCase();
        if (repo.existsByEmployeeCodeIgnoreCase(code)) {
            throw new ConflictException("Employee code already exists: " + code);
        }
        if (repo.existsByEmailIgnoreCase(email)) {
            throw new ConflictException("Email already exists: " + email);
        }
        Employee e = new Employee();
        apply(e, req, code, email);
        e.setActive(req.active() == null ? Boolean.TRUE : req.active());
        return EmployeeResponse.from(repo.save(e));
    }

    public List<EmployeeResponse> findAll() {
        return repo.findAll().stream().map(EmployeeResponse::from).toList();
    }

    public EmployeeResponse findById(Long id) {
        return EmployeeResponse.from(find(id));
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest req) {
        Employee e = find(id);
        String code = req.employeeCode().trim();
        String email = req.email().trim().toLowerCase();
        if (repo.existsByEmployeeCodeIgnoreCaseAndIdNot(code, id)) {
            throw new ConflictException("Employee code already exists: " + code);
        }
        if (repo.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new ConflictException("Email already exists: " + email);
        }
        apply(e, req, code, email);
        if (req.active() != null) {
            e.setActive(req.active());
        }
        return EmployeeResponse.from(repo.save(e));
    }

    @Transactional
    public EmployeeResponse deactivate(Long id) {
        Employee e = find(id);
        e.setActive(false);
        return EmployeeResponse.from(repo.save(e));
    }

    /** The logged-in employee's own profile, found by the email in their token. */
    public EmployeeResponse me(String email) {
        Employee e = repo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No employee profile found for your account. Ask HR to create one with your email."));
        return EmployeeResponse.from(e);
    }

    private void apply(Employee e, EmployeeRequest req, String code, String email) {
        e.setEmployeeCode(code);
        e.setFullName(req.fullName().trim());
        e.setEmail(email);
        e.setDepartment(req.department());
        e.setDesignation(req.designation());
        e.setJoiningDate(req.joiningDate());
        e.setSalary(req.salary());
    }

    private Employee find(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    }
}
