package com.example.LMS.Controllers;

import com.example.LMS.Services.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/results")
public class ResultController {



        @Autowired
        private ResultService resultService;

        @GetMapping("/student/{studentId}")
        public ResponseEntity<?> getStudentResults(
                @PathVariable Long studentId) {

            return ResponseEntity.ok(
                    resultService.getStudentResults(studentId)
            );
        }
    }
