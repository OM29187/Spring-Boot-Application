package com.example.demo.controller;

import com.example.demo.entity.Employee;

import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable String id) {
        String received = id == null ? null : id.trim();
        System.out.println("GET /api/employees received id -> '" + received + "'");
        try {
            Employee emp = service.getEmployeeById(received);
            return ResponseEntity.ok(emp);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body("Employee Not Found: " + received);
        }
    }

    @PostMapping
    public ResponseEntity<?> addEmployee(@RequestBody Employee emp) {
        try {
            return ResponseEntity.ok(service.addEmployee(emp));	
        	} catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable String id, @RequestBody Employee emp) {
        try {
            return ResponseEntity.ok(service.updateEmployee(id, emp));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

   
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {
        try {
            service.deleteEmployee(id);
            return ResponseEntity.ok("Deleted Successfully");
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> user) {

        String username = user.get("username").trim();
        String password = user.get("password").trim();

        if (username.equals("admin") && password.equals("admin123")) {
            return ResponseEntity.ok("SUCCESS");
        } else {
            return ResponseEntity.status(401).body("FAIL");
        }
    }


}
