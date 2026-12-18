
package com.bank.enterprise.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestDecisionDTO {

    @NotNull(message = "Manager ID is required")
    private Long managerId;

    @Size(max = 500, message = "Comment must not exceed 500 characters")
    private String decisionComment;
}
