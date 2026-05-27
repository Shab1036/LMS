package com.example.LMS.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="Users")
public class Users {


            @Id
            @GeneratedValue(strategy=GenerationType.IDENTITY)
            Long id;

            @Column(nullable = false,length = 100)
            String name;
            @Column(nullable = false,length = 100,unique = true)
            String email;
            @Column(nullable = false,length = 255)
            String password;
            @Column(nullable = false,length = 255)
            String hpw;
            @Column(nullable = false,length = 50)
            String role;

          @Column(nullable = false)
            String  phone;
            @Column(nullable = false)
            private Boolean active=true;
            private String deviceToken;

//
//    public Users(int id, String name, String email, String password, String role, String phone, Boolean active, String hpw) {
//        this.id = id;
//        this.name = name;
//        this.email = email;
//        this.password = password;
//        this.hpw = hpw;
//        this.role = role;
//        this.phone = phone;
//        this.active = active;
//    }
//
//    public Users() {
//    }
//
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public String getRole() {
//        return role;
//    }
//
//    public void setRole(String role) {
//        this.role = role;
//    }
//
//    public String getHpw() {
//        return hpw;
//    }
//
//    public void setHpw(String hpw) {
//        this.hpw = hpw;
//    }
//
//    public Boolean getActive() {
//        return active;
//    }
//
//    public void setActive(Boolean active) {
//        this.active = active;
//    }


}
