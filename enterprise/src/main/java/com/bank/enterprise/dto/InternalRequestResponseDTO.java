
package com.bank.enterprise.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InternalRequestResponseDTO {

    private Long requestId;

    private String title;
    private String description;
    private LocalDateTime requestDate;
    private String status;
    private String priority;

    private Long requesterId;
    private Long departmentId;

    private String requesterName;
    private String departmentName;
    private String approverName;

    private String decisionComment;
    private LocalDateTime decisionDate;
}
