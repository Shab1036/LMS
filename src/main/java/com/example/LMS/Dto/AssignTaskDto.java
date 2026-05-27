package com.example.LMS.Dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignTaskDto {
    private Long tutorId;
    private Long studentId;
    private String title;
    private String description;
    private String deadline;
}