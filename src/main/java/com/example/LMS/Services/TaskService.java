package com.example.LMS.Services;

import com.example.LMS.Models.Task;
import java.util.List;

public interface TaskService {
    Task assignTask(Long tutorId, Long studentId,
                    String title, String description, String deadline);
    Task submitTask(Long taskId, Long studentId, String submissionText);
    Task reviewTask(Long taskId, String feedback);
    List<Task> getTasksForStudent(Long studentId);
    List<Task> getTasksByTutor(Long tutorId);
    String notifyAllStudents(String title, String message);
}