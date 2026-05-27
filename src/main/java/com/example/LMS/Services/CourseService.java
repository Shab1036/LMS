package com.example.LMS.Services;

import com.example.LMS.Dto.CreateCourse;
import com.example.LMS.Models.Course;
import com.example.LMS.Models.Test;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    Course createCourse(CreateCourse dto);
    List<Course> getAllCourses();

    List<Test> getTestByCourse(Long cid);


}
