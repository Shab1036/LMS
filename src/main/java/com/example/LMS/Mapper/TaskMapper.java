package com.example.LMS.Mapper;

import com.example.LMS.Dto.TaskResponseDto;
import com.example.LMS.Dto.UserSummaryDto;
import com.example.LMS.Models.Task;

public class TaskMapper {

    public static TaskResponseDto toDto(Task task) {
        TaskResponseDto dto = new TaskResponseDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setDeadline(task.getDeadline());
        dto.setStatus(task.getStatus());
        dto.setSubmissionText(task.getSubmissionText());
        dto.setSubmittedAt(task.getSubmittedAt());
        dto.setFeedback(task.getFeedback());

        // student — only safe fields
        UserSummaryDto student = new UserSummaryDto(
                task.getStudent().getId(),
                task.getStudent().getName(),
                task.getStudent().getEmail(),
                task.getStudent().getRole()
           //    task.getStudent().getPhone()
        );
        dto.setStudent(student);

        // tutor — only safe fields
        UserSummaryDto tutor = new UserSummaryDto(
                task.getTutor().getId(),
                task.getTutor().getName(),
                task.getTutor().getEmail(),
                task.getTutor().getRole()
               // task.getTutor().getPhone()
        );
        dto.setTutor(tutor);

        return dto;
    }
}