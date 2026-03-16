package com.employee.login.service;
import com.employee.login.model.Employee;
import com.employee.login.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class EmployeeService {

	    @Autowired
	    private EmployeeRepository employeeRepository;
	    
	    // Get all employees
	    public List<Employee> getAllEmployees() {
	        return employeeRepository.findAll();
	    }

	    // Get employee by ID
	    public Employee getEmployeeById(Long id) {
	        Optional<Employee> optional = employeeRepository.findById(id);
	        return optional.orElse(null);
	    }

	    // Save or update employee
	    public void saveEmployee(Employee employee) {
	        employeeRepository.save(employee);
	    }

	    // Delete employee
	    public void deleteEmployeeById(Long id) {
	        employeeRepository.deleteById(id);
	       
	        }

	    }
	
