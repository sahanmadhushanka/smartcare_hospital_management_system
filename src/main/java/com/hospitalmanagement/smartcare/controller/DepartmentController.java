package com.hospitalmanagement.smartcare.controller;

import com.hospitalmanagement.smartcare.entity.Department;
import com.hospitalmanagement.smartcare.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        return ResponseEntity.ok(departmentService.addDepartment(department));
    }

    @GetMapping
    public ResponseEntity<List<Department>> viewDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }
}