package com.bank.enterprise.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InternalRequestRequestDTO {

    @NotBlank(message = "Request title is required")
    @Size(max = 150)
    private String title;

    @NotBlank(message = "Request description is required")
    @Size(max = 1000)
    private String description;

    @NotBlank(message = "Priority is required")
    private String priority;

    @NotNull(message = "Requester ID is required")
    private Long requesterId;

    @NotNull(message = "Department ID is required")
    private Long departmentId;
}