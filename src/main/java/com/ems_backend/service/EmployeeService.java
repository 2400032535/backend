package com.ems_backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems_backend.entity.Employee;
import com.ems_backend.repository.EmployeeRepository;

@Service
public class EmployeeService {

@Autowired	
private EmployeeRepository repository;

//CREATE
public Employee saveEmployee(Employee employee)
{
	return repository.save(employee);
}

//READ ALL

public List<Employee> getAllEmployees() {
    return repository.findAll();
}

//READ BY ID

public Employee getEmployeeById(int id) {
    return repository.findById(id).orElse(null);
}

//UPDATE

public Employee updateEmployee(Employee employee) {
    return repository.save(employee);
}

//DELETE

public void deleteEmployee(int id) {
    repository.deleteById(id);
}


}

