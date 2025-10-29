package com.hoaiphong.validationdemo.dto.request;

import com.hoaiphong.validationdemo.configuration.Translator;
import com.hoaiphong.validationdemo.groups.OnCreate;
import com.hoaiphong.validationdemo.groups.OnUpdate;
import com.hoaiphong.validationdemo.validation.PasswordMatch;
import com.hoaiphong.validationdemo.validation.UniqueEmail;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@PasswordMatch
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {

    @NotBlank(message = "{student.name.notblank}")
    @Size(min = 2, max = 50, message = "Tên phải từ 2–50 ký tự")
    private String name;

    @NotNull(message = "Ngày sinh không được null")
    @Past(message = "Ngày sinh phải là trong quá khứ")
    private LocalDate dateOfBirth;

    @Email(message = "Email không hợp lệ")
    @UniqueEmail
    private String email;

    @Pattern(regexp = "^(male|female|other)$", message = "Giới tính chỉ nhận male, female, hoặc other")
    private String gender;
//    @EnumPattern(name = "gender", regexp = "MALE|FEMALE|OTHER")
//    private StudentGender gender;


    @Null(groups = OnUpdate.class, message = "phải null khi update")
    @NotNull(groups = OnCreate.class, message = "k đc null khi create")
    private String password;

    @Null(groups = OnUpdate.class, message = "phải null khi update")
    @NotNull(groups = OnCreate.class, message = "k đc null khi create")
    private String confirmPassword;

    @Valid
    @NotEmpty(message = "Danh sách môn học không được rỗng")
    private List<@Valid SubjectRequest> subjects;
}
