
package com.bank.enterprise.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
// to know the duedate to submit the task (deadline);

@Entity
@Table(name = "tasks")
@NoArgsConstructor
@Getter
@Setter
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;
    private String title;
    private String description;
    private String status;
    private LocalDate dueDate;

    //ManyToOne: becuase the req can be many tasks;
    @ManyToOne
    @JoinColumn(name = "request_id")
    private InternalRequest request;

    @ManyToOne
    @JoinColumn(name = "assigned_to_id")
    private Employee assignedTo;



}
