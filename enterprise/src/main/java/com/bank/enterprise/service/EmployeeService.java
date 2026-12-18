package com.bank.enterprise.service;

import com.bank.enterprise.dto.EmployeeRequestDTO;
import com.bank.enterprise.dto.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeDTO);

    List<EmployeeResponseDTO> getAllEmployees();

    EmployeeResponseDTO getEmployeeById(Long id);

    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO employeeDTO);

    void deleteEmployee(Long id);
}