package com.zeynepdogru.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.zeynepdogru.model.Employee;
import com.zeynepdogru.model.UpdateEmployee;

@Repository
public class EmployeeRepository {
 
	@Autowired
	private List<Employee> employeeList; 
	
	public List<Employee> getAllEmployees(){
		return employeeList;
	}
	
	private Employee findEmployee(Integer id) {
		Employee findEmployee=null;
		for(Employee employee:employeeList) {
			if(id.equals(employee.getId())) {
				findEmployee= employee;
				break;
			}
		}
		return findEmployee;
	}
	
	public Employee getEmployeeById(Integer id) {
		return findEmployee(id);
	}
	
	public List<Employee> getEmployeeWithParams(String firstname, String lastname){
		List <Employee> withparamList =new ArrayList<>();
		
		if(firstname==null && lastname==null) {
			return getAllEmployees();
		}
		
		for(Employee employee: employeeList) {
		if(firstname!=null && lastname!=null) {
			if(employee.getFirstName().equalsIgnoreCase(firstname)  && employee.getLastName().equalsIgnoreCase(lastname) ){
				withparamList.add(employee);
			}
		}
		else if (firstname!=null && lastname==null) {
			if(employee.getFirstName().equalsIgnoreCase(firstname)) {
				withparamList.add(employee);
			}
		}
		else {
			if(employee.getLastName().equalsIgnoreCase(lastname)) {
				withparamList.add(employee);
			}
		}
		
		}
		return withparamList;
	}
	
	public void	saveEmployee(Employee newEmployee) {
		employeeList.add(newEmployee);
		System.out.println("Ekleme işlemi başarı ile gerçekleşti");
	}

	public void deleteEmployee(Integer id) {
		if(findEmployee(id)!=null) {
		employeeList.remove(findEmployee(id));
		
	}}
	
	public Employee updateEmployee(Integer id, UpdateEmployee request) {
		Employee find = findEmployee(id);
		if(find!=null) {
			deleteEmployee(id);
			Employee updateemployee= new Employee();
			updateemployee.setId(id);
			updateemployee.setFirstName(request.getFirstName());
			updateemployee.setLastName(request.getLastName());
			
			employeeList.add(updateemployee);
			return updateemployee;
		}
		return null;
	}
	
}
