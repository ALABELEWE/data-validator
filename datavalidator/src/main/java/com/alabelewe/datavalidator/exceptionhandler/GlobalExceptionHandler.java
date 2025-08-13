package com.alabelewe.datavalidator.exceptionhandler;

import com.alabelewe.datavalidator.payload.ConstraintViolation;
import com.alabelewe.datavalidator.exception.APIException;
import com.alabelewe.datavalidator.exception.InvalidEmailException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Objects;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        ProblemDetail validationProblemDetail = ProblemDetail.forStatusAndDetail(BAD_REQUEST, ex.getMessage());

        List<ConstraintViolation> errors = ex.getFieldErrors()
                .stream()
                .map(violation -> ConstraintViolation.builder()
                        .message(violation.getDefaultMessage())
                        .fieldName(violation.getField())
                        .rejectedValue(Objects.isNull(violation.getRejectedValue()) ?
                                "null":
                                violation.getRejectedValue().toString())
                        .build())
                .toList();
        validationProblemDetail.setProperty("errors", errors);
        return validationProblemDetail;
    }

    @ExceptionHandler(InvalidEmailException.class)
    public ProblemDetail invalidEmail(InvalidEmailException invalidEmailException) {
        return invalidEmailException.toProblemDetail();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleIllegalArgumentException(IllegalArgumentException e) {
        return ProblemDetail.forStatusAndDetail(BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ErrorResponse handleAllException(Exception e) {
        return ErrorResponse
                .builder(e, INTERNAL_SERVER_ERROR, e.getMessage())
                .build();
    }

    @ExceptionHandler(APIException.class)
    public ProblemDetail handleAPIException(APIException apiException) {
        return apiException.toProblemDetail();
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(BAD_REQUEST)
    public ProblemDetail handleUniquenessViolationException(DataIntegrityViolationException dataIntegrityViolationException) {
        if(!(dataIntegrityViolationException.getCause() instanceof ConstraintViolationException)){
            return ProblemDetail.forStatusAndDetail(BAD_REQUEST, dataIntegrityViolationException.getMessage());
        }
        ConstraintViolationException constraintViolationException =
                (ConstraintViolationException) dataIntegrityViolationException.getCause();
        String message = determineConstraintViolationMessage(constraintViolationException.getConstraintViolations().toString());
        return ProblemDetail.forStatusAndDetail(BAD_REQUEST, message);
    }


    private String determineConstraintViolationMessage(String constraintName) {
        return "SSN must be unique";
    }

}
