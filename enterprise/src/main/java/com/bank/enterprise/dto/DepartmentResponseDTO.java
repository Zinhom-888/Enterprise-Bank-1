package com.bank.enterprise.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentResponseDTO {

    private Long departmentId;
    private String name;
    private String description;
    private String location;
    private String status;
    private Long managerId;
    private String managerName;
}