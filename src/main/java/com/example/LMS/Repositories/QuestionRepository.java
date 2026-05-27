package com.example.LMS.Repositories;

import com.example.LMS.Models.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question,Long> {


    List<Question> findByTestId(Long testId);
    boolean existsByTest_IdAndQuestion(Long testId, String question);

}
