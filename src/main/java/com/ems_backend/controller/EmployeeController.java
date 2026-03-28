package com.ems_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems_backend.entity.Employee;
import com.ems_backend.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {



		 @Autowired
		    private EmployeeService service;

		    // GET ALL
		    @GetMapping("/employees")
		    public List<Employee> getAllEmployees() 
		    {
		        return service.getAllEmployees();
		    }

		    // GET BY ID
		    @GetMapping("/employees/{id}")
		    public Employee getEmployeeById(@PathVariable int id)
		    {
		        return service.getEmployeeById(id);
		    }

		    // CREATE
		    @PostMapping("/employees")
		    public Employee createEmployee(@RequestBody Employee employee) {
		        return service.saveEmployee(employee);
		    }

		    // UPDATE
		    @PutMapping("/employees/{id}")
		    public Employee updateEmployee(@PathVariable Long id,
		                                   @RequestBody Employee employee) {
		        return service.updateEmployee(employee);
		    }

		    // DELETE
		    @DeleteMapping("/employees/{id}")
		    public String deleteEmployee(@PathVariable int id) {
		        service.deleteEmployee(id);
		        return "Employee deleted successfully!";
		    }
		
	}


