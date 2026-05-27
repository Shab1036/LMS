package com.example.LMS.Controllers;

import com.example.LMS.Dto.LoginDto;
import com.example.LMS.Dto.SignupDto;
import com.example.LMS.Dto.SubmitRequest;
import com.example.LMS.Dto.TestCreateDto;
import com.example.LMS.Models.Test;
import com.example.LMS.Models.Users;
import com.example.LMS.Repositories.AuthRepository;
import com.example.LMS.Services.AuthServiceImpl;
import com.example.LMS.Services.SubmitTestImpl;
import com.example.LMS.Services.TestServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class UserController {
    public static String uploadDirectory = System.getProperty("user.dir") + "/src/main/ImageDir/Images";

    @Autowired
    AuthServiceImpl authservice;

    @Autowired
    AuthRepository repo;

    @Autowired
    TestServiceImpl testService;

    @Autowired
    SubmitTestImpl submitTestService;

    @PostMapping("/signup")
    public ResponseEntity<?> CreateNewUser(@RequestBody  SignupDto dto){
      return ResponseEntity.ok(authservice.registerUser(dto));
    }
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody  LoginDto ldto){
      return ResponseEntity.ok(authservice.signinUser(ldto));
    }

    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String adminPage() {
        return "Welcome Admin!";
    }

    @GetMapping("/student/profile")
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    public String studentPage() {
        return "Welcome Student!";
    }

    @GetMapping("/tutor/profile")
    @PreAuthorize("hasAuthority('ROLE_TUTOR')")
    public String tutorPage() {
        return "Welcome Tutor!";
    }

//    @PostMapping("/saveUserData")
//    public String saveUserinDB(@ModelAttribute Users user,
//                               @RequestParam("profileImg") MultipartFile file, HttpServletRequest request)
//            throws IOException, java.io.IOException {
//        String originalFileName = file.getOriginalFilename();
//        Path filenameAndPath = Paths.get(uploadDirectory, originalFileName);
//        Files.write(filenameAndPath, file.getBytes());
//        String baseUrl = request.getScheme() + "://" +
//                request.getServerName() + ":" +
//                request.getServerPort();
//        String imageUrl = baseUrl + "/images/" + originalFileName;
//      //  user.setImg(filenameAndPath.toString());
//        user.setImg(imageUrl);
//
//        return authservice.saveUserRecord(user);
//
//    }

    @PostMapping("/save-token")
    public String saveToken(@RequestParam Long userId,
                            @RequestParam String token) {

        Users user = repo.findById(userId).orElseThrow();
        user.setDeviceToken(token);
        repo.save(user);

        return "Token saved";
    }










}
