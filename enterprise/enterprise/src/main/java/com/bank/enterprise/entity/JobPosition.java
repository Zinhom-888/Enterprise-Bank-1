package com.bank.enterprise.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "job_positions")
@NoArgsConstructor
@Getter
@Setter
public class JobPosition {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobPositionId;
    private String title;
    private String description;


    public JobPosition(String title, String description) {
        this.title = title;
        this.description = description;
    }



}