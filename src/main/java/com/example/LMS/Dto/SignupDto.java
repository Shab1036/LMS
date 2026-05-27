package com.example.LMS.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class SignupDto {
    String name;
    String email;
    String password;
    String role;
    String phone;

}
