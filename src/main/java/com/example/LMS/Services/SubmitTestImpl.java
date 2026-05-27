package com.example.LMS.Services;

import com.example.LMS.Dto.AnswerRequest;
import com.example.LMS.Models.Question;
import com.example.LMS.Models.Result;
import com.example.LMS.Models.StudentAnswer;

import com.example.LMS.Models.Test;
import com.example.LMS.Repositories.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmitTestImpl implements SubmitTest {

    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private StudentAnswerRepository studentAnswerRepo;

    @Autowired
    private AuthRepository userRepo;

    @Autowired
    private TestRepository testRepo;

    @Autowired
    private ResultRepository resultRepo;

    @Override
    public Result submitTest(Long studentId, Long testId, List<AnswerRequest> answers) {

        Test test = testRepo.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test not found"));

        LocalDateTime endTime = test.getStartTime().plusMinutes(test.getDuration());

        if (LocalDateTime.now().isAfter(endTime)) {
            throw new RuntimeException("Test expired");
        }
        if (LocalDateTime.now().isBefore(test.getStartTime())) {
            throw new RuntimeException("Test not started yet");
        }

        //  3. PREVENT MULTIPLE SUBMISSION
        if (resultRepo.existsByStudentIdAndTestId(studentId, testId)) {
            throw new RuntimeException("Test already submitted");
        }

        int score = 0;

        for (AnswerRequest ans : answers) {

            Question q = questionRepo.findById(ans.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question not found"));

            if (q.getCorrectAnswer().equals(ans.getSelectedAnswer())) {
                score++;
            }

            StudentAnswer sa = new StudentAnswer();
            sa.setStudent(userRepo.findById(studentId).orElseThrow());
            sa.setTest(testRepo.findById(testId).orElseThrow());
            sa.setQuestion(q);
            sa.setSelectedAnswer(ans.getSelectedAnswer());

            studentAnswerRepo.save(sa);
        }



        int totalQuestions = answers.size();

        double percentage =
                (score * 100.0) / totalQuestions;

        Result result = new Result();

        result.setScore(score);
        result.setTotalQuestions(totalQuestions);

        result.setPercentage(percentage);

        if (percentage >= 40) {
            result.setStatus("PASS");
        } else {
            result.setStatus("FAIL");
        }

        result.setSubmittedAt(LocalDateTime.now());

        result.setStudent(userRepo.findById(studentId).orElseThrow());

        result.setTest(test);

        return resultRepo.save(result);
    }




}
