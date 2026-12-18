package com.bank.enterprise.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequestDTO {

    @NotBlank(message = "Task title is required")
    @Size(max = 150)
    private String title;

    @NotBlank(message = "Task description is required")
    @Size(max = 1000)
    private String description;

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    @NotNull(message = "Request ID is required")
    private Long requestId;

    @NotNull(message = "Assigned employee ID is required")
    private Long assignedToId;
}