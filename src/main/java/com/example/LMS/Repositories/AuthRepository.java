package com.example.LMS.Repositories;

import com.example.LMS.Models.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.query.Procedure;

import java.util.List;
import java.util.Optional;

public interface AuthRepository extends JpaRepository<Users,Long> {
    @Transactional
    @Modifying
    @Procedure(procedureName = "signup_user")
    void createUser(String name,String email,String pw,String hpw,String role,String phone);

    Optional<Users> findByEmail(String email);

    Optional<Users> findByEmailAndPassword(String email, String password);


    List<Users> findByRole(String role);

}
