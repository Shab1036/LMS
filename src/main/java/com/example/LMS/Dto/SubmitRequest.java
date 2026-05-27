package com.example.LMS.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SubmitRequest {
    private Long studentId;
    private Long testId;
    private List<AnswerRequest> answers;


}
