
package com.bank.enterprise.service;

import com.bank.enterprise.dto.EmployeeRequestDTO;
import com.bank.enterprise.dto.EmployeeResponseDTO;
import com.bank.enterprise.entity.Department;
import com.bank.enterprise.entity.Employee;
import com.bank.enterprise.entity.JobPosition;
import com.bank.enterprise.entity.Role;
import com.bank.enterprise.repository.DepartmentRepository;
import com.bank.enterprise.repository.EmployeeRepository;
import com.bank.enterprise.repository.JobPositionRepository;
import com.bank.enterprise.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final JobPositionRepository jobPositionRepository;
    private final RoleRepository roleRepository;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository,
            JobPositionRepository jobPositionRepository,
            RoleRepository roleRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.jobPositionRepository = jobPositionRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeDTO) {

        Department department = departmentRepository
                .findById(employeeDTO.getDepartmentId()).orElse(null);

        JobPosition jobPosition = jobPositionRepository
                .findById(employeeDTO.getJobPositionId()).orElse(null);

        Role role = roleRepository
                .findById(employeeDTO.getRoleId()).orElse(null);

        if (department == null || jobPosition == null || role == null) {
            return null;
        }

        Employee employee = new Employee();

        employee.setFullName(employeeDTO.getFullName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setPhone(employeeDTO.getPhone());
        employee.setUsername(employeeDTO.getUsername());
        employee.setPassword(employeeDTO.getPassword());
        employee.setAccountStatus(employeeDTO.getAccountStatus());
        employee.setHireDate(employeeDTO.getHireDate());

        employee.setDepartment(department);
        employee.setJobPosition(jobPosition);
        employee.setRole(role);

        Employee savedEmployee = employeeRepository.save(employee);

        return mapToResponseDTO(savedEmployee);
    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id).orElse(null);

        if (employee == null) {
            return null;
        }

        return mapToResponseDTO(employee);
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO employeeDTO) {

        Employee existingEmployee = employeeRepository.findById(id).orElse(null);

        if (existingEmployee == null) {
            return null;
        }

        Department department = departmentRepository
                .findById(employeeDTO.getDepartmentId()).orElse(null);

        JobPosition jobPosition = jobPositionRepository
                .findById(employeeDTO.getJobPositionId()).orElse(null);

        Role role = roleRepository
                .findById(employeeDTO.getRoleId()).orElse(null);

        if (department == null || jobPosition == null || role == null) {
            return null;
        }

        existingEmployee.setFullName(employeeDTO.getFullName());
        existingEmployee.setEmail(employeeDTO.getEmail());
        existingEmployee.setPhone(employeeDTO.getPhone());
        existingEmployee.setUsername(employeeDTO.getUsername());
        existingEmployee.setAccountStatus(employeeDTO.getAccountStatus());
        existingEmployee.setHireDate(employeeDTO.getHireDate());

        existingEmployee.setDepartment(department);
        existingEmployee.setJobPosition(jobPosition);
        existingEmployee.setRole(role);

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return mapToResponseDTO(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    private EmployeeResponseDTO mapToResponseDTO(Employee employee) {

        return new EmployeeResponseDTO(
                employee.getEmployeeId(),
                employee.getFullName(),
                employee.getEmail(),
                employee.getPhone(),
                employee.getUsername(),
                employee.getAccountStatus(),
                employee.getHireDate(),

                employee.getDepartment().getDepartmentId(),
                employee.getJobPosition().getJobPositionId(),
                employee.getRole().getRoleId(),

                employee.getDepartment().getName(),
                employee.getJobPosition().getTitle(),
                employee.getRole().getName()
        );
    }
}
