
package com.bank.enterprise.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
//to know the date of making the req
@Entity
@Table(name = "internal_requests")
@NoArgsConstructor
@Getter
@Setter
public class InternalRequest {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;
    private String title;
    private String description;
    private LocalDateTime requestDate;
    private String status;
    private String priority;
    private String decisionComment;
    private LocalDateTime decisionDate;


    @ManyToOne
    @JoinColumn(name = "requester_id")
    private Employee requester;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "approver_id")
    private Employee approver;
    // in the first the approver == null;


}
