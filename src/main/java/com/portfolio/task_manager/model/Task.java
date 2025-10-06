package com.portfolio.task_manager.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "tasks")
public class Task {
    public enum Status{
        TODO,
        IN_PROGRESS,
        DONE
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;
    private String title;
    private String description;
    private Integer deadline;
    @Enumerated(EnumType.STRING)
    private Status status;
}