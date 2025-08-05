package com.bway.springtest.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.bway.springtest.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}


