package com.alabelewe.datavalidator.exception;

import org.springframework.http.ProblemDetail;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException(String message) {
        super( "Invalid email "+ message);
    }

    public ProblemDetail toProblemDetail() {
        return ProblemDetail.forStatusAndDetail(BAD_REQUEST, this.getMessage());
    }
}