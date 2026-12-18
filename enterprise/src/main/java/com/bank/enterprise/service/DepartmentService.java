package com.bank.enterprise.service;

import com.bank.enterprise.dto.DepartmentRequestDTO;
import com.bank.enterprise.dto.DepartmentResponseDTO;

import java.util.List;

public interface DepartmentService {

    DepartmentResponseDTO createDepartment(DepartmentRequestDTO departmentDTO);

    List<DepartmentResponseDTO> getAllDepartments();

    DepartmentResponseDTO getDepartmentById(Long id);

    DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO departmentDTO);

    void deleteDepartment(Long id);
}