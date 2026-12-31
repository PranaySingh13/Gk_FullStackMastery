package com._RESTful_APIs.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Locale;

//Creating the custom validator
public class NoTestWordValidator implements ConstraintValidator<NoTestWord, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        return !value.toLowerCase(Locale.ROOT).contains("test");
    }
}
