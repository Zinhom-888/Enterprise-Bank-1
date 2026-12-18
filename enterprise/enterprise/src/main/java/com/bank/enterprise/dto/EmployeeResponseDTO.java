package com.bank.enterprise.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDTO {

    private Long employeeId;

    private String fullName;
    private String email;
    private String phone;
    private String username;
    private String accountStatus;
    private LocalDate hireDate;

    private Long departmentId;
    private Long jobPositionId;
    private Long roleId;

    private String departmentName;
    private String jobPositionTitle;
    private String roleName;
}