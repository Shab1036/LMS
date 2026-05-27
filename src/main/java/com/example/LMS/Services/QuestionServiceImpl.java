package com.example.LMS.Services;

import com.example.LMS.Models.Question;
import com.example.LMS.Repositories.QuestionRepository;
import com.example.LMS.Repositories.TestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
    public class QuestionServiceImpl implements QuestionService {

        @Autowired
        private QuestionRepository questionRepo;

        @Autowired
        private TestRepository testRepo;

        @Override
        public Question addQuestion(Question q, Long testId) {
            q.setTest(testRepo.findById(testId).orElseThrow());
            return questionRepo.save(q);
        }

        @Override
        public List<Question> getQuestionsByTest(Long testId) {

            return questionRepo.findByTestId(testId);
        }
    }

