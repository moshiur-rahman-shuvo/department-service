package com.rms.department_service.controller;

import com.rms.department_service.dto.DepartmentReqDto;
import com.rms.department_service.dto.DepartmentResDto;
import com.rms.department_service.service.DepartmentServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
@AllArgsConstructor
public class DepartmentController {
    private final DepartmentServiceImpl departmentService;

    @PostMapping
    public ResponseEntity<DepartmentResDto> createDepartment(@RequestBody DepartmentReqDto dto) {
        DepartmentResDto response = departmentService.createDepartment(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DepartmentResDto>> getAllDepartments() {
        List<DepartmentResDto> departments = departmentService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResDto> getDepartmentById(@PathVariable Long id) {
        DepartmentResDto response = departmentService.getDepartmentById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResDto> updateDepartment(@PathVariable Long id, @RequestBody DepartmentReqDto dto) {
        DepartmentResDto response = departmentService.updateDepartment(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
