package com.example.LMS.Dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestResponseDto {
    private Long id;
    private String title;
    private String subject;
    private LocalDateTime startTime;
    private Integer duration;
    private LocalDateTime endTime;
    private String filePath;
    private LocalDate testDate;
    private UserSummaryDto tutor;   // ← no password
    private String courseName;      // ← just the name, not full object
    private Long courseId;
}