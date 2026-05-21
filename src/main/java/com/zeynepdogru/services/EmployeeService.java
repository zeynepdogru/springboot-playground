package com.zeynepdogru.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zeynepdogru.model.Employee;
import com.zeynepdogru.model.UpdateEmployee;
import com.zeynepdogru.repository.EmployeeRepository;


@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	public List<Employee> getAllEmployees(){
		return employeeRepository.getAllEmployees();
	}
	
	public Employee getEmployeeById(Integer id) {
		return employeeRepository.getEmployeeById(id);
	}

	public List<Employee> getEmployeeWithParams(String firstname, String lastname){
		return employeeRepository.getEmployeeWithParams(firstname, lastname);
	}
	
	public void saveEmployee(Employee newEmployee) {
	 employeeRepository.saveEmployee(newEmployee);
	}
	
	public void deleteEmployee(Integer id) {
		 employeeRepository.deleteEmployee(id);
	}
	
	public Employee updateEmployee(Integer id, UpdateEmployee updateemployee ) {
		return employeeRepository.updateEmployee(id, updateemployee);
	}
	

}
