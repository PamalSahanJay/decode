package com.example.decode.controller;

import com.example.decode.entity.Department;
import com.example.decode.service.DepartmentService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/dept")
    public ResponseEntity<String> getDepartmentById() {
//        return ResponseEntity.ok("Department details");
//        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body("Error");
        String data = departmentService.getDepartmentDetails();
        return ResponseEntity.ok(data);
    }

    @GetMapping("/allDeps")
    public ResponseEntity<List<Department>> getAllDepartments() {

        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PostMapping("/saveDept")
    public ResponseEntity<Department> saveDepartment(@RequestBody Department department) {
        Department dept = departmentService.saveDepartment(department);
        return ResponseEntity.ok(dept);
    }

    @GetMapping("getDeptById/{id}")
    public ResponseEntity<Department> getDepartmentByName(@PathVariable("id") Long id) {
        Department dept = departmentService.getDepById(id);
        return ResponseEntity.ok(dept);
    }
}
