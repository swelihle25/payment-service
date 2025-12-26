package com.mzansifleet.core.exception;

import java.time.LocalDateTime;

public class GenericErrorResponse {

    private String errorCode; //For business-level error identifiers NOT the HTTP status codes
    private String message;
    private LocalDateTime localDateTime;

    public GenericErrorResponse(String errorCode, String message, LocalDateTime localDateTime) {
        this.errorCode = errorCode;
        this.message = message;
        this.localDateTime = localDateTime;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }
    
}
