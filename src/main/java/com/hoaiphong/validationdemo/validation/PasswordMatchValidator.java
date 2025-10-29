package com.hoaiphong.validationdemo.validation;

import com.hoaiphong.validationdemo.dto.request.StudentRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, StudentRequest> {

    @Override
    public boolean isValid(StudentRequest value, ConstraintValidatorContext context) {
        if (value.getPassword() == null || value.getConfirmPassword() == null) return true;
        return value.getPassword().equals(value.getConfirmPassword());
    }
}
