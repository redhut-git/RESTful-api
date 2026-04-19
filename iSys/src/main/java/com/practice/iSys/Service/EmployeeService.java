package com.practice.iSys.Service;

import org.springframework.stereotype.Service;
import com.practice.iSys.Repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import com.practice.iSys.DTO.EmployeeDTO;
import com.practice.iSys.Entity.Employee;


@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Create a new employee
    public Employee createEmployee(EmployeeDTO dto) {
        Employee employee = new Employee(dto.getFirstName(), dto.getLastName(), dto.getAge(), dto.getAddress());
        return repository.save(employee);
    }

    // Update an existing employee
    public Employee updateEmployee(Long id, EmployeeDTO dto) {
        Employee existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setAge(dto.getAge());
        existing.setAddress(dto.getAddress());
        return repository.save(existing);
    }

    // Delete an employee
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}
