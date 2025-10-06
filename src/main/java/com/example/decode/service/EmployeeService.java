package com.example.decode.service;

import com.example.decode.entity.Employee;
import com.example.decode.repository.EmployeeRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

//    public List<Employee> getEmployeesWithSalaryGreaterThan(Double salary) {
//        return employeeRepository.findBySalaryGreaterThan(salary);
//    }
}
