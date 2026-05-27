package com.example.LMS.Services;

import com.example.LMS.Models.Task;
import com.example.LMS.Models.Users;
import com.example.LMS.Repositories.AuthRepository;
import com.example.LMS.Repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepo;

    @Autowired
    private AuthRepository userRepo;

    @Autowired
    private FirebaseService firebaseService;

    @Override
    public Task assignTask(Long tutorId, Long studentId,
                           String title, String description,
                           String deadline) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setDeadline(LocalDate.parse(deadline));
        task.setStatus("ASSIGNED");
        task.setTutor(userRepo.findById(tutorId).orElseThrow());
        task.setStudent(userRepo.findById(studentId).orElseThrow());

        Task saved = taskRepo.save(task);

        // notify the student
        String token = saved.getStudent().getDeviceToken();
        if (token != null) {
            firebaseService.sendNotification(
                    token,
                    "New Task Assigned",
                    title + " — due " + deadline
            );
        }
        return saved;
    }

    @Override
    public Task submitTask(Long taskId, Long studentId,
                           String submissionText) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getStudent().getId().equals(studentId)) {
            throw new RuntimeException("Not your task");
        }
        if (task.getStatus().equals("SUBMITTED")) {
            throw new RuntimeException("Already submitted");
        }

        task.setSubmissionText(submissionText);
        task.setStatus("SUBMITTED");
        task.setSubmittedAt(LocalDateTime.now());
        Task saved = taskRepo.save(task);

        // notify the tutor
        String token = saved.getTutor().getDeviceToken();
        if (token != null) {
            firebaseService.sendNotification(
                    token,
                    "Task Submitted",
                    saved.getStudent().getName() + " submitted: " + saved.getTitle()
            );
        }
        return saved;
    }

    @Override
    public Task reviewTask(Long taskId, String feedback) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setFeedback(feedback);
        task.setStatus("REVIEWED");
        Task saved = taskRepo.save(task);

        // notify the student
        String token = saved.getStudent().getDeviceToken();
        if (token != null) {
            firebaseService.sendNotification(
                    token,
                    "Task Reviewed",
                    "Your task '" + saved.getTitle() + "' has been reviewed!"
            );
        }
        return saved;
    }

    @Override
    public List<Task> getTasksForStudent(Long studentId) {
        return taskRepo.findByStudentId(studentId);
    }

    @Override
    public List<Task> getTasksByTutor(Long tutorId) {
        return taskRepo.findByTutorId(tutorId);
    }

    @Override
    public String notifyAllStudents(String title, String message) {
        List<Users> students = userRepo.findByRole("STUDENT");
        int sent = 0;
        for (Users student : students) {
            if (student.getDeviceToken() != null) {
                firebaseService.sendNotification(
                        student.getDeviceToken(), title, message
                );
                sent++;
            }
        }
        return "Notification sent to " + sent + " students";
    }
}
