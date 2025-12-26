package com.mzansifleet.core.util;

public enum ErrorCodes {

    FIELD_VALIDATION("INVALID_INPUT", "This represents a field validation error"),
    MEMBER_EXISTS("MEMBER_EXISTS", "This means that the record already exists"),
    UNKNOWN_DATABASE_ERROR("DATABASE_ERROR", "Represents an unknow error that occurred in the database"),
    NOT_FOUND("NOT_FOUND", "Represent a record that do not exist or not found");

    private String code;
    private String description;

    ErrorCodes(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
