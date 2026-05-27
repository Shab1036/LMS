package com.example.LMS.Models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private LocalDate deadline;
    private String status; // ASSIGNED, SUBMITTED, REVIEWED
    private String submissionText;
    private LocalDateTime submittedAt;
    private String feedback;

    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private Users student;

    @ManyToOne
    @JoinColumn(name = "assigned_by")
    private Users tutor;
}