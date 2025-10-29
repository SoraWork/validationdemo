package com.hoaiphong.validationdemo.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubjectRequest {

    @NotBlank(message = "Tên môn học không được để trống")
    private String subjectName;

    @DecimalMin(value = "0.0", message = "Điểm phải ≥ 0")
    @DecimalMax(value = "10.0", message = "Điểm phải ≤ 10")
    private Double score;
}
