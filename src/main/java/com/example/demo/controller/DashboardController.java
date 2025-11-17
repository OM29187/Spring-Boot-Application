package com.example.demo.controller;

import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    private EmployeeService service;

    @GetMapping
    public Map<String, Object> getStats() {

        Map<String, Object> stats = new HashMap<>();

        var employees = service.getAllEmployees();

        stats.put("totalEmployees", employees.size());

        // Department count
        Map<String, Long> deptCount = new HashMap<>();
        employees.forEach(emp -> {
            deptCount.put(emp.getDepartment(),
                    deptCount.getOrDefault(emp.getDepartment(), 0L) + 1);
        });
        stats.put("departmentCount", deptCount);

        // Salary stats
        double avgSalary = employees.stream().mapToDouble(e -> e.getSalary()).average().orElse(0);
        double maxSalary = employees.stream().mapToDouble(e -> e.getSalary()).max().orElse(0);
        double minSalary = employees.stream().mapToDouble(e -> e.getSalary()).min().orElse(0);

        stats.put("avgSalary", avgSalary);
        stats.put("maxSalary", maxSalary);
        stats.put("minSalary", minSalary);

        return stats;
    }
}
