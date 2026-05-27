package com.example.LMS.Controllers;

import com.example.LMS.Dto.AssignTaskDto;
import com.example.LMS.Mapper.TaskMapper;
import com.example.LMS.Models.Task;
import com.example.LMS.Services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/assign")
    public ResponseEntity<?> assignTask(@RequestBody AssignTaskDto dto) {
        Task task = taskService.assignTask(
                dto.getTutorId(), dto.getStudentId(),
                dto.getTitle(), dto.getDescription(), dto.getDeadline()
        );
        return ResponseEntity.ok(TaskMapper.toDto(task)); // ← wrap here
    }

    @PostMapping("/submit/{taskId}")
    public ResponseEntity<?> submitTask(
            @PathVariable Long taskId,
            @RequestParam Long studentId,
            @RequestParam String submissionText) {
        Task task = taskService.submitTask(taskId, studentId, submissionText);
        return ResponseEntity.ok(TaskMapper.toDto(task)); // ← wrap here
    }

    @PostMapping("/review/{taskId}")
    public ResponseEntity<?> reviewTask(
            @PathVariable Long taskId,
            @RequestParam String feedback) {
        Task task = taskService.reviewTask(taskId, feedback);
        return ResponseEntity.ok(TaskMapper.toDto(task)); // ← wrap here
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentTasks(@PathVariable Long studentId) {
        return ResponseEntity.ok(
                taskService.getTasksForStudent(studentId)
                        .stream()
                        .map(TaskMapper::toDto)
                        .toList()
        );
    }

    @GetMapping("/tutor/{tutorId}")
    public ResponseEntity<?> getTutorTasks(@PathVariable Long tutorId) {
        return ResponseEntity.ok(
                taskService.getTasksByTutor(tutorId)
                        .stream()
                        .map(TaskMapper::toDto)
                        .toList()
        );
    }
}