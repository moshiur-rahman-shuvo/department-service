package com.rms.department_service.service;

import com.rms.department_service.dto.DepartmentReqDto;
import com.rms.department_service.dto.DepartmentResDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DepartmentService {
    DepartmentResDto createDepartment(DepartmentReqDto dto);
    List<DepartmentResDto> getAllDepartments();
    DepartmentResDto getDepartmentById(Long id);
    DepartmentResDto updateDepartment(Long id, DepartmentReqDto dto);
    void deleteDepartment(Long id);
}
