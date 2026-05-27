package com.example.LMS.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TestCreateDto {

        private String title;
        private String subject;
        private LocalDateTime startTime;
        private Integer duration; // in minutes
        private Long courseId;

    }


