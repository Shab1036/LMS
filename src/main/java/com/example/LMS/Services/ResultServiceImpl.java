package com.example.LMS.Services;

import com.example.LMS.Models.Result;
import com.example.LMS.Repositories.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultServiceImpl implements  ResultService {


        @Autowired
          ResultRepository resultRepo;

        @Override
        public List<Result> getStudentResults(Long studentId) {
            return resultRepo.findByStudentId(studentId);
        }
    }

