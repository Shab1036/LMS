package com.example.LMS.Repositories;

import com.example.LMS.Models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStudentId(Long studentId);
    List<Task> findByTutorId(Long tutorId);
}