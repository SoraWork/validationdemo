package com.hoaiphong.validationdemo.dto;

import com.hoaiphong.validationdemo.groups.OnCreate;
import com.hoaiphong.validationdemo.groups.OnUpdate;
import com.hoaiphong.validationdemo.validation.PasswordMatch;
import com.hoaiphong.validationdemo.validation.UniqueEmail;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@PasswordMatch
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {

    @Null(groups = OnCreate.class, message = "ID phải null khi tạo mới")
    @NotNull(groups = OnUpdate.class, message = "ID bắt buộc khi cập nhật")
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 2, max = 50, message = "Tên phải từ 2–50 ký tự")
    private String name;

    @NotNull(message = "Tuổi không được null")
    @Min(value = 18, message = "Tuổi tối thiểu là 18")
    @Max(value = 60, message = "Tuổi tối đa là 60")
    private Integer age;

    @Email(message = "Email không hợp lệ")
    @UniqueEmail
    private String email;

    @Pattern(regexp = "^(male|female|other)$", message = "Giới tính chỉ nhận male, female, hoặc other")
    private String gender;

    @NotBlank(message = "Mật khẩu không được trống")
    private String password;

    @NotBlank(message = "Xác nhận mật khẩu không được trống")
    private String confirmPassword;

    @Valid
    @NotEmpty(message = "Danh sách môn học không được rỗng")
    private List<@Valid SubjectRequest> subjects;
}
