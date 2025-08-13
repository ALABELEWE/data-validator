package com.alabelewe.datavalidator.exception;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.ProblemDetail;

import static org.springframework.http.HttpStatus.CONFLICT;

public class APIException extends DuplicateKeyException {

    public APIException(String message) {
        super("User Already exist: " +message);
    }

    public APIException(String message, Throwable cause) {
        super("User Already Exist: " + message, cause);
    }

    public ProblemDetail toProblemDetail() {
        return ProblemDetail.forStatusAndDetail(CONFLICT, this.getMessage());
    }
}
