package com.example.LMS.Services;

import com.example.LMS.Dto.CreateCourse;
import com.example.LMS.Models.Course;
import com.example.LMS.Models.Test;
import com.example.LMS.Repositories.CourseRepository;
import com.example.LMS.Repositories.TestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService{
    @Autowired
    private CourseRepository courseRepo;

    @Autowired
    TestRepository testRepo;

    @Override
    public Course createCourse(CreateCourse dto) {
        Course course = new Course();

        course.setCourseName(dto.getCourseName());
        course.setDescription(dto.getDescription());
        course.setDuration(dto.getDuration());
        course.setFee(dto.getFee());

        return courseRepo.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }
    @Override
    public List<Test> getTestByCourse(Long cid) {
        return testRepo.findByCourse_Id(cid);
    }


}
