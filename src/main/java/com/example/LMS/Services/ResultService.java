package com.example.LMS.Services;

import com.example.LMS.Models.Result;

import java.util.List;

public interface ResultService {
    public List<Result> getStudentResults(Long studentId);
}
