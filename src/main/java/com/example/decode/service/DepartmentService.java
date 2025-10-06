package com.example.decode.service;

import com.example.decode.entity.Department;
import com.example.decode.repository.DepartmentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    public final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }


    public String getDepartmentDetails() {
        return "Department details from Service";
    }

    public List<Department> getAllDepartments() {

        return departmentRepository.findAll();
    }

    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public Department getDepById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }
}
