package com.hoaiphong.validationdemo.validation;

import com.hoaiphong.validationdemo.repository.StudentRepository;
import jakarta.validation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (email == null || email.isBlank()) return true;
        return !studentRepository.existsByEmail(email);
    }
}
