package com.example.LMS.Mapper;

import com.example.LMS.Dto.TestResponseDto;
import com.example.LMS.Dto.UserSummaryDto;
import com.example.LMS.Models.Test;

public class TestMapper {

    public static TestResponseDto toDto(Test test) {

        TestResponseDto dto = new TestResponseDto();
        dto.setId(test.getId());
        dto.setTitle(test.getTitle());
        dto.setSubject(test.getSubject());
        dto.setStartTime(test.getStartTime());
        dto.setDuration(test.getDuration());
        dto.setEndTime(test.getEndTime());
        dto.setFilePath(test.getFilePath());
        dto.setTestDate(test.getTestDate());

        // tutor — safe fields only
        if (test.getTutor() != null) {
            UserSummaryDto tutor = new UserSummaryDto(
                    test.getTutor().getId(),
                    test.getTutor().getName(),
                    test.getTutor().getEmail(),
                    test.getTutor().getRole()
                   // test.getTutor().getPhone()
            );
            dto.setTutor(tutor);
        }

        // course — just the name
        System.out.println(test.getCourse());
        if (test.getCourse() != null) {
            dto.setCourseName(test.getCourse().getCourseName());
            dto.setCourseId(test.getCourse().getId());

        }
        System.out.println(dto);
        return dto;
    }
}