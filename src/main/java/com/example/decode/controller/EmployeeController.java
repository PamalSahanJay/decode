package com.example.decode.controller;

import com.example.decode.entity.Employee;
import com.example.decode.service.EmployeeService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/employeeById")
    public ResponseEntity<String> getEmployeeById() {
        return ResponseEntity.ok("Employee details");
    }

    @PostMapping("/saveEmp")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
        Employee savedEmp = employeeService.saveEmployee(employee);
        return ResponseEntity.ok(savedEmp);
    }

//    @GetMapping("getEmps?salaryGreaterThan={salary}")
//    public ResponseEntity<List<Employee>> getEmployeesWithHighestSalary( @RequestParam("salary") Double salary) {
//        List<Employee> emps = employeeService.getEmployeesWithSalaryGreaterThan(salary);
//        return ResponseEntity.ok(emps);
//    }

}
