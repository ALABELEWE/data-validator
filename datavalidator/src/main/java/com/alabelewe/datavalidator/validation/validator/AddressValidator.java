package com.alabelewe.datavalidator.validation.validator;




import com.alabelewe.datavalidator.model.Address;
import com.alabelewe.datavalidator.payload.StateFormat;
import com.alabelewe.datavalidator.validation.validationgroup.ValidAddress;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static io.micrometer.common.util.StringUtils.isBlank;
import static java.util.Objects.isNull;


public class AddressValidator implements ConstraintValidator<ValidAddress, Address> {
    private static final Map<StateFormat, Pattern> STATE_FORMAT_REGEX =
            Map.of(StateFormat.ANSI, Pattern.compile("^[A-Z]{2}$"),
                    StateFormat.ISO, Pattern.compile("^[A-Z]{2}-[A-Z]{2}$"));

    private StateFormat stateFormat;

    @Override
    public void initialize(ValidAddress constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
        this.stateFormat = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(Address address, ConstraintValidatorContext constraintValidatorContext) {
        if(isNull(address)) return false;
        if(isBlank(address.getName()) || isBlank(address.getCity())) return false;

        Matcher matcher = STATE_FORMAT_REGEX.get(stateFormat).matcher(address.getState());
        if(!matcher.matches()) {
            constraintValidatorContext.disableDefaultConstraintViolation();
            constraintValidatorContext.buildConstraintViolationWithTemplate("Invalid State: " )
                    .addPropertyNode("state")
                    .addConstraintViolation();
            return false;
        }
        return true;
    }
}

