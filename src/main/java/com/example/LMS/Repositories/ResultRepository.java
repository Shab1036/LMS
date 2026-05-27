package com.example.LMS.Repositories;

import com.example.LMS.Models.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result,Integer> {


        boolean existsByStudentIdAndTestId(Long studentId, Long testId);

       List<Result> findByStudentId(Long studentId);

    }


