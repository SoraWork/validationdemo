package com.hoaiphong.validationdemo.dto.response;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {
    private Long id;
    private String name;
    private Integer age;
    private String email;
    private String gender;
    private List<SubjectResponse> subjects;
}
