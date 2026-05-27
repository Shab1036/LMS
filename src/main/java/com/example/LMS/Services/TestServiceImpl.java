package com.example.LMS.Services;

import com.example.LMS.Dto.TestCreateDto;
import com.example.LMS.Models.Question;
import com.example.LMS.Models.Test;
import com.example.LMS.Models.Users;
import com.example.LMS.Repositories.AuthRepository;
import com.example.LMS.Repositories.CourseRepository;
import com.example.LMS.Repositories.QuestionRepository;
import com.example.LMS.Repositories.TestRepository;
import jakarta.transaction.Transactional;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class TestServiceImpl  implements TestService{
    @Autowired
    private TestRepository testRepo;

    @Autowired
    private AuthRepository userRepo;

    @Autowired
    private FirebaseService firebaseService;

    @Autowired
    QuestionRepository questionRepo;

    @Autowired
    CourseRepository courseRepo;

    @Autowired
    QuestionService questionService;

    @Override
    public Test createTest(TestCreateDto dto, Long tutorId) {

        Test test = new Test();
        test.setTitle(dto.getTitle());
        test.setSubject(dto.getSubject());
        test.setStartTime(dto.getStartTime());
        test.setDuration(dto.getDuration());
        LocalDateTime endTime = test.getStartTime()
                .plusMinutes(test.getDuration());
        test.setEndTime( endTime);
        test.setFilePath("excel_upload");

        test.setTestDate(test.getStartTime().toLocalDate());
        test.setTutor(userRepo.findById(tutorId).orElseThrow());
        test.setCourse(courseRepo.findById(dto.getCourseId()).orElseThrow());

        // optional
       // test.setCourse(courseRepo.findById().orElseThrow());
        test.setTutor(userRepo.findById(tutorId).orElseThrow());
        Test savedTest=testRepo.save(test);
        scheduleNotification(savedTest);

        return savedTest;
    }
    @Transactional
    @Override
    public String uploadExcel(MultipartFile file,
                              Long tutorId,
                              String title,
                              Long courseId,
                              String subject,
                              String startTime,
                              Integer duration) {

        try {
            //  1. CREATE TEST
            Test test = new Test();
            test.setTitle(title);
            test.setSubject(subject);
            LocalDateTime start = LocalDateTime.parse(startTime);
            test.setStartTime(start);

            test.setDuration(duration);
            test.setEndTime(start.plusMinutes(duration));
            test.setTestDate(start.toLocalDate());
            test.setTutor(userRepo.findById(tutorId).orElseThrow());
            test.setCourse(courseRepo.findById(courseId).orElseThrow());
            test.setFilePath(file.getOriginalFilename());
            Test savedTest = testRepo.save(test);


            //  2. READ EXCEL
            Workbook workbook = new XSSFWorkbook(file.getInputStream());
            Sheet sheet = workbook.getSheetAt(2);
            System.out.println(sheet.getSheetName());


            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                Question q = new Question();

                q.setQuestion(getCellValue(row.getCell(0)));
                q.setOptionA(getCellValue(row.getCell(1)));
                q.setOptionB(getCellValue(row.getCell(2)));
                q.setOptionC(getCellValue(row.getCell(3)));
                q.setOptionD(getCellValue(row.getCell(4)));
                q.setCorrectAnswer(getCellValue(row.getCell(5)));
                q.setTest(savedTest);

                System.out.println("Saving: " + q.getQuestion());
                boolean exists = questionRepo
                        .existsByTest_IdAndQuestion(savedTest.getId(), q.getQuestion());

                System.out.println(exists);
                if (!exists) {
//                    questionRepo.save(q);
//                    //questionService.addQuestion(q, test.getId());
                    Question saved = questionRepo.saveAndFlush(q);
                    System.out.println("Saved ID: " + saved.getId());
                }
            }
            return "Upload Success";
        }
        catch (Exception e) {
//            e.printStackTrace();
//            return "Upload Failed";
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();

            case NUMERIC:
                return String.valueOf((int) cell.getNumericCellValue());

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            default:
                return "";
        }
    }



    @Override
    public List<Test> getAllTests() {

        return testRepo.findAll();
    }

    @Override
    public Test getTestById(Long id) {
        return testRepo.findById(id).orElseThrow();
    }




    @Override
    public String getTestStatus(Test test) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = test.getStartTime();
        LocalDateTime end = start.plusMinutes(test.getDuration());

        if (now.isBefore(start)) {
            return "UPCOMING";
        } else if (now.isAfter(start) && now.isBefore(end)) {
            return "ACTIVE";
        } else {
            return "COMPLETED";
        }
    }

    @Override
    public void scheduleNotification(Test test) {

        LocalDateTime startTime = test.getStartTime();

        long delay = java.time.Duration
                .between(LocalDateTime.now(), startTime)
                .toMillis();

        if (delay < 0) return; // already started

        new java.util.Timer().schedule(new java.util.TimerTask() {
            @Override
            public void run() {

                sendNotificationToStudents(test);
            }
        }, delay);
    }



    public void sendNotificationToStudents(Test test) {

        List<Users> students = userRepo.findByRole("STUDENT");

        for (Users student : students) {

            if (student.getDeviceToken() != null) {

                firebaseService.sendNotification(
                        student.getDeviceToken(),
                        "Test Started",
                        test.getTitle() + " is live now!"
                );
            }
        }
    }


    public String notifyAllStudents(String title, String message) {

        List<Users> students = userRepo.findByRole("STUDENT");

        int sent = 0;
        for (Users student : students) {
            if (student.getDeviceToken() != null) {
                firebaseService.sendNotification(
                        student.getDeviceToken(),
                        title,
                        message
                );
                sent++;
            }
        }
        return "Notification sent to " + sent + " students";


    }


}
