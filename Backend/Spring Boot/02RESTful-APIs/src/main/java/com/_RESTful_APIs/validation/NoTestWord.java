package com._RESTful_APIs.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = NoTestWordValidator.class)
@Target({
        ElementType.FIELD,
        ElementType.PARAMETER,
        ElementType.RECORD_COMPONENT
})
@Retention(RetentionPolicy.RUNTIME)
//Creating custom annotation
public @interface NoTestWord {

    String message() default
            "Product name must not contain the word test";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

//- @Constraint: Connects the annotation to its validator.
//- validatedBy: Identifies the validator implementation.
//- @Target: Defines where the annotation can be applied.
//- @Retention(RUNTIME): Keeps the annotation available at runtime.
//- message(): Default validation error message.
//- groups() and payload(): Required Bean Validation constraint members.
