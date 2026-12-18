package com.bank.enterprise.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "departments")
@NoArgsConstructor
@Getter
@Setter
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;
    private String name;
    private String description;
    private String location;
    private String status;



    public Department(String name, String description, String location, String status) {
        this.name = name;
        this.description = description;
        this.location = location;
        this.status = status;
    }

    // add a valid in service;
    @OneToOne
    @JoinColumn(name = "manager_id", unique = true)
    private Employee manager;

}

