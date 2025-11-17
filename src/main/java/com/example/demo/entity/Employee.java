package com.example.demo.entity;

import javax.persistence.Entity;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name = "EMPLOYEE")
public class Employee {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;   // ← Change Long → String

    private String name;
    private String department;
    private Double salary;

    public Employee() {}

    public Employee(String id ,String name, String department, Double salary) {
    	  this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }	

    public String getId() {
        return id;
    }


	public void setId(String id) {
	    this.id = id;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

    // Getters and setters
}
