package com.example.LMS.Services;

import com.example.LMS.Dto.LoginDto;
import com.example.LMS.Dto.LoginResponse;
import com.example.LMS.Dto.SignupDto;
import org.springframework.stereotype.Service;

public interface AuthService {

    String registerUser(SignupDto signdto);
    LoginResponse signinUser(LoginDto logdto);
}

