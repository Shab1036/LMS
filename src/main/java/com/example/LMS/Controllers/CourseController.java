package com.example.LMS.Controllers;


import com.example.LMS.Dto.CreateCourse;
import com.example.LMS.Models.Course;
import com.example.LMS.Services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
    @RequestMapping("/course")
    public class CourseController {

        @Autowired
        private CourseService courseService;

        @PostMapping("/create")
        public ResponseEntity<?> createCourse(@RequestBody CreateCourse dto) {
            Course course = courseService.createCourse(dto);

            return ResponseEntity.ok(
                    Map.of(
                            "message", "Course created successfully",
                            "data", course
                    ));
        }

        @GetMapping("/all")
        public ResponseEntity<?> getAllCourses() {
            return ResponseEntity.ok(courseService.getAllCourses());
        }

    @GetMapping("/gettest/course/{cid}")
    public ResponseEntity<?> getTestByCourse(@PathVariable Long cid) {
        return ResponseEntity.ok(courseService.getTestByCourse(cid));
    }


}


