package com.zeynepdogru.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zeynepdogru.model.Employee;

@Configuration
public class AppConfig {

	@Bean
	List<Employee> employeeList(){
		List<Employee> employeelist= new ArrayList<>();
		employeelist.add(new Employee (1, "Zeynep", "Dogru"));
		employeelist.add(new Employee (2, "Ayşe", "Aslan"));
		employeelist.add(new Employee (3, "Melike", "Yılmaz"));
		employeelist.add(new Employee (4, "Zehra", "Akın"));
		employeelist.add(new Employee (5, "Zeynep", "Deniz"));
		
		return employeelist;
	}
}
