package com.alabelewe.datavalidator.validation.validationgroup;

import com.alabelewe.datavalidator.payload.StateFormat;
import com.alabelewe.datavalidator.validation.validator.AddressValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AddressValidator.class)
public @interface ValidAddress {
    String message() default "Invalid or null Address provided";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    StateFormat value() default StateFormat.ANSI;
}