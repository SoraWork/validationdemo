package com.hoaiphong.validationdemo.validation;

import com.hoaiphong.validationdemo.configuration.Translator;
import jakarta.validation.*;
import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UniqueEmailValidator.class)
public @interface UniqueEmail {
    String message() default "{student.email.exist}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}