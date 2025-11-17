package com.example.demo.repository;

import java.util.List;

import com.example.demo.entity.Employee;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface EmployeeRepository extends JpaRepository<Employee, String> {
	
	@Query(value = "SELECT * FROM EMPLOYEE", nativeQuery = true)
	    List<Employee> findAllEmployees();
	
	boolean existsByName(String name);

}

