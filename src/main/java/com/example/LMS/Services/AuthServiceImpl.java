package com.example.LMS.Services;

import com.example.LMS.Dto.LoginDto;
import com.example.LMS.Dto.LoginResponse;
import com.example.LMS.Dto.SignupDto;
import com.example.LMS.Models.Users;
import com.example.LMS.Repositories.AuthRepository;
import com.example.LMS.Security.JwtUtil;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class AuthServiceImpl implements AuthService{

    @Autowired
    public AuthRepository repo;

    @Autowired
    PasswordEncoder passwordEncoder;

  //  BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();

    @Autowired
    AuthenticationManager authManager;

    @Autowired
    JwtUtil jwtUtil;



    @Transactional
    @Override
    public String registerUser(SignupDto signdto){
        System.out.println("Signup Method");
        Optional<Users> exists=repo.findByEmail(signdto.getEmail());
        if(exists.isPresent()){
            return  "Email already exists";
        }
        String hpw=passwordEncoder.encode(signdto.getPassword());
        System.out.println(hpw);
        repo.createUser(signdto.getName(),signdto.getEmail(),signdto.getPassword(),
                hpw,signdto.getRole(),signdto.getPhone());
        return "User registered successfully";
    }

    @Transactional()
    @Override
    public LoginResponse signinUser(LoginDto logdto){
//        System.out.println("Inside Login");
//        Optional<Users> isExist=repo.findByEmail(logdto.getEmail());
//        if(isExist.isEmpty()){
//            return "Email not exist";
//        }
//        Users user=isExist.get();
//        if(passwordEncoder.matches(logdto.getPw(),user.getHpw())){
//            return "Login Success";
//        }
//        return "Password Mismatch";

        Authentication authentication=authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        logdto.getEmail(),logdto.getPw()
                )
        );

        if(authentication.isAuthenticated()){
            Users user=repo.findByEmail(logdto.getEmail()).get();
            String token=jwtUtil.generateToken(user);
            return new LoginResponse(user.getName(),user.getEmail(),token);

        }
        throw new RuntimeException("Invalid Credentials");
    }
}
