package com.example.LMS.Services;

import com.example.LMS.Dto.TestCreateDto;
import com.example.LMS.Models.Test;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface TestService {


        Test createTest(TestCreateDto dto, Long tutorId);

        String uploadExcel(MultipartFile file,
                           Long tutorId,
                           String title,
                           Long courseId,
                           String subject,
                           String startTime,
                           Integer duration);

        List<Test> getAllTests();
        Test getTestById(Long id);



       String getTestStatus(Test test);

        void scheduleNotification(Test test);
}
