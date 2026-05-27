package com.example.LMS.Dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDto {
    private Long id;
    private String title;
    private String description;
    private LocalDate deadline;
    private String status;
    private String submissionText;
    private LocalDateTime submittedAt;
    private String feedback;
    private UserSummaryDto student;
    private UserSummaryDto tutor;
}