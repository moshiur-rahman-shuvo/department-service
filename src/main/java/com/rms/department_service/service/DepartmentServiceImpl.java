package com.rms.department_service.service;

import com.rms.department_service.dto.DepartmentReqDto;
import com.rms.department_service.dto.DepartmentResDto;
import com.rms.department_service.entity.Department;
import com.rms.department_service.repository.DepartmentRepository;
import jdk.swing.interop.SwingInterOpUtils;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    @Override
    public DepartmentResDto createDepartment(DepartmentReqDto dto) {
        System.out.println("*********** CREATING DEPARTMENT ***********");
        Department department = modelMapper.map(dto, Department.class);
        department.setId(null);
        Department saved = departmentRepository.save(department);
        return modelMapper.map(saved, DepartmentResDto.class);
    }

    @Override
    public List<DepartmentResDto> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(department -> modelMapper.map(department, DepartmentResDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentResDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        return modelMapper.map(department, DepartmentResDto.class);
    }

    @Override
    public DepartmentResDto updateDepartment(Long id, DepartmentReqDto dto) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        department.setName(dto.getName());
        department.setCode(dto.getCode());
        department.setAddress(dto.getAddress());
        department.setHod(dto.getHod());
        Department saved = departmentRepository.save(department);
        return modelMapper.map(saved, DepartmentResDto.class);
    }

    @Override
    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("Department not found with id: " + id);
        }
        System.out.println("*********** DELETING DEPARTMENT WITH ID: " + id + " ***********");
        departmentRepository.deleteById(id);
    }
}
