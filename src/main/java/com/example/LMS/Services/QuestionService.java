package com.example.LMS.Services;

import com.example.LMS.Models.Question;

import java.util.List;

public interface QuestionService {

        Question addQuestion(Question q, Long testId);
        List<Question> getQuestionsByTest(Long testId);
    }


