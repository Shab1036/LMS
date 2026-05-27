package com.example.LMS.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tests")
public class Test {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String subject;
    private LocalDateTime startTime;
    private Integer duration;
    private LocalDateTime endTime;
    private String filePath ;
    private LocalDate testDate ;

    @ManyToOne
    @JoinColumn(name = "tutor_id")
    private Users tutor;

    @ManyToOne
    @JoinColumn(name="course_id")
    private Course course;
  //  private String course;  //to return in test response



}
