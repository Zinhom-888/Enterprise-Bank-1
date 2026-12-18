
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
public class TaskResponseDTO {

    private Long taskId;

    private String title;
    private String description;
    private String status;
    private LocalDate dueDate;

    private Long requestId;
    private Long assignedToId;

    private String requestTitle;
    private String assignedToName;
}
