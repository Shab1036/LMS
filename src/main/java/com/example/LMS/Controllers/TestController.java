package com.example.LMS.Controllers;

import com.example.LMS.Dto.SubmitRequest;
import com.example.LMS.Dto.TestCreateDto;

import com.example.LMS.Mapper.TestMapper;
import com.example.LMS.Models.Test;
import com.example.LMS.Services.SubmitTestImpl;

import com.example.LMS.Services.TestServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.util.Map;

    @RestController
    @RequestMapping("/tests")
    public class TestController {

        @Autowired
        private TestServiceImpl testService;


        @Autowired
        SubmitTestImpl submitTestService;


    @PostMapping("/create")
    public ResponseEntity<?> createTest(@RequestBody TestCreateDto dto,
                                        @RequestParam Long tutorId) {

        Test testResponse= testService.createTest(dto, tutorId);
        return ResponseEntity.ok(TestMapper.toDto(testResponse));
    }

    @GetMapping("/getall")
    public ResponseEntity<?> getAllTests() {
            return ResponseEntity.ok(testService.getAllTests().stream().map(TestMapper::toDto).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTest(@PathVariable Long id) {
            return ResponseEntity.ok(TestMapper.toDto(testService.getTestById(id)));
    }




    @PostMapping("/submit")
    public ResponseEntity<?> submitTest(@RequestBody SubmitRequest request) {

        return ResponseEntity.ok(
                submitTestService.submitTest(
                        request.getStudentId(),
                        request.getTestId(),
                        request.getAnswers()
                )
        );
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadQuestions(
            @RequestParam("file") MultipartFile file,
            @RequestParam Long tutorId,
            @RequestParam String title,
            @RequestParam String subject,
            @RequestParam Long courseId,
            @RequestParam String startTime,
            @RequestParam Integer duration) {

        return ResponseEntity.ok(
                testService.uploadExcel(file, tutorId, title,courseId, subject, startTime, duration)
        );
    }



    @ PostMapping("/notify/{testId}")
    public ResponseEntity<?> notifyStudents(@PathVariable Long testId) {
        Test test = testService.getTestById(testId);
        testService.sendNotificationToStudents(test);
        return ResponseEntity.ok(
                Map.of("message", "Notifications sent to all students")
        );
    }
    // Add this in TaskController.java
    @PostMapping("/notify-all")
    public ResponseEntity<?> notifyAll(
            @RequestParam String title,
            @RequestParam String message) {

        return ResponseEntity.ok(
                Map.of("result", testService.notifyAllStudents(title, message))
        );
    }

    }

