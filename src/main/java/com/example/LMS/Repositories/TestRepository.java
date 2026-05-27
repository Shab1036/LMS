package com.example.LMS.Repositories;

import com.example.LMS.Models.Test;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestRepository extends JpaRepository<Test,Long> {
    List<Test> findByCourse_Id(Long courseId);

}
