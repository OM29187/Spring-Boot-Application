package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public Employee getEmployeeById(String id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found"));
    }

    public Employee addEmployee(Employee emp) {
        // generate custom ID if not provided
        if (emp.getId() == null || emp.getId().isBlank()) {
            emp.setId(generateCustomId());
        } else {
            // ensure no duplicate
            if (repo.existsById(emp.getId())) {
                throw new RuntimeException("Employee ID already exists");
            }
        }

        if (repo.existsByName(emp.getName())) {
            throw new RuntimeException("Employee Already Exists");
        }

        return repo.save(emp);
    }

    public Employee updateEmployee(String id, Employee newData) {
        Employee emp = repo.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found"));
        emp.setName(newData.getName());
        emp.setDepartment(newData.getDepartment());
        emp.setSalary(newData.getSalary());
        return repo.save(emp);
    }

 
    // simple ID generator: EMP001, EMP002 ...
    private String generateCustomId() {
        long count = repo.count() + 1;
        // ensure uniqueness if items deleted — find next free id
        String id;
        do {
            id = String.format("EMP%03d", count++);
        } while (repo.existsById(id));
        return id;
    }
    
    public void deleteEmployee(String id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }
        repo.deleteById(id);
    }

}
