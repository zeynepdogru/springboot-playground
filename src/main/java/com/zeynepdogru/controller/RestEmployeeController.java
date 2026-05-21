package com.zeynepdogru.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zeynepdogru.model.Employee;
import com.zeynepdogru.model.UpdateEmployee;
import com.zeynepdogru.services.EmployeeService;



@RestController
 @RequestMapping(path = "/rest/api/employee-list")
public class RestEmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
    @GetMapping(path = "/all")
	public List<Employee> getAllEmployees(){
		return employeeService.getAllEmployees();
	}
    
    @GetMapping(path = "/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) {
    	return employeeService.getEmployeeById(id);
    }
	
    @GetMapping(path="/params")
    public List<Employee> getEmployeeWithParams(@RequestParam (required = false) String firstname, @RequestParam (required = false) String lastname){
    	return employeeService.getEmployeeWithParams(firstname, lastname);
    }
    
    @PostMapping(path="/save")
    public void saveEmployee(@RequestBody Employee newEmployee) {
    	employeeService.saveEmployee(newEmployee);
    }
    
    @DeleteMapping(path="/delete/{id}")
    public void deleteEmployee(@PathVariable Integer id) {
       employeeService.deleteEmployee(id);
    }
    
    @PutMapping(path="/update/{id}")
    public Employee updateEmployee(@PathVariable Integer id, @RequestBody UpdateEmployee updateemployee) {
    	return employeeService.updateEmployee(id, updateemployee);
    }
    
    
    
    
    
    
    
    
    
    
}
