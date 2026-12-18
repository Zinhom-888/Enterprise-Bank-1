
package com.bank.enterprise.service;

import com.bank.enterprise.dto.DepartmentRequestDTO;
import com.bank.enterprise.dto.DepartmentResponseDTO;
import com.bank.enterprise.entity.Department;
import com.bank.enterprise.entity.Employee;
import com.bank.enterprise.repository.DepartmentRepository;
import com.bank.enterprise.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DepartmentServiceImpl(
            DepartmentRepository departmentRepository,
            EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO dto) {
        Department department = new Department(
                dto.getName(),
                dto.getDescription(),
                dto.getLocation(),
                dto.getStatus()
        );

        Department saved = departmentRepository.save(department);

        if (dto.getManagerId() != null) {
            setDepartmentManager(saved, dto.getManagerId());
            saved = departmentRepository.save(saved);
        }

        return mapToResponseDTO(saved);
    }

    @Override
    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public DepartmentResponseDTO getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id).orElse(null);
        return department == null ? null : mapToResponseDTO(department);
    }

    @Override
    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO dto) {
        Department department = departmentRepository.findById(id).orElse(null);

        if (department == null) {
            return null;
        }

        department.setName(dto.getName());
        department.setDescription(dto.getDescription());
        department.setLocation(dto.getLocation());
        department.setStatus(dto.getStatus());

        if (dto.getManagerId() != null) {
            setDepartmentManager(department, dto.getManagerId());
        }

        return mapToResponseDTO(departmentRepository.save(department));
    }

    @Override
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }

    private void setDepartmentManager(Department department, Long managerId) {
        Employee manager = employeeRepository.findById(managerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));

        if (manager.getDepartment() == null ||
                !manager.getDepartment().getDepartmentId()
                        .equals(department.getDepartmentId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Manager must belong to this department");
        }

        department.setManager(manager);
    }

    private DepartmentResponseDTO mapToResponseDTO(Department department) {
        Long managerId = null;
        String managerName = null;

        if (department.getManager() != null) {
            managerId = department.getManager().getEmployeeId();
            managerName = department.getManager().getFullName();
        }

        return new DepartmentResponseDTO(
                department.getDepartmentId(),
                department.getName(),
                department.getDescription(),
                department.getLocation(),
                department.getStatus(),
                managerId,
                managerName
        );
    }
}
