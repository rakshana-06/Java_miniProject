package com.employee.login.repository;
import com.employee.login.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository//used for database operations
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
