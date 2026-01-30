package com.example.demo.service;
import com.example.demo.entity.Employee;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    
    Employee getEmployeeById(Long id);
    void deleteEmployee(Long id);
    Employee updateEmployee(Long id, Employee employee);
    Page<Employee> getAllEmployeespagination(Pageable pageable);

}
