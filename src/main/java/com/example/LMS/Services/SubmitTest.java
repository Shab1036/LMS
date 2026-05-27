package com.example.LMS.Services;

import com.example.LMS.Dto.AnswerRequest;
import com.example.LMS.Models.Result;

import java.util.List;

public interface SubmitTest {
    public Result submitTest(Long studentId, Long testId, List<AnswerRequest> answers);
}
