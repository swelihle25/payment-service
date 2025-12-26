package com.mzansifleet.core.exception;

import com.mzansifleet.core.util.ErrorCodes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.persistence.PersistenceException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalControllerAdvice {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<GenericErrorResponse>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception) { // 1. getting the runtime object of 'MethodArgumentNotValidException'

        //2. get all errors and validation messages and store them in an array
        List<ObjectError> allErrors = exception.getBindingResult().getAllErrors();
        List<GenericErrorResponse> errorsResponseList = new ArrayList<>();
        for (ObjectError error : allErrors) {
            errorsResponseList.add(
                    new GenericErrorResponse(ErrorCodes.FIELD_VALIDATION.getCode(), error.getDefaultMessage(), LocalDateTime.now())
            );
        }

        //3. send error responses array
        return new ResponseEntity<>(errorsResponseList, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersistenceException.class)
    public ResponseEntity<GenericErrorResponse> handlePersistenceException(PersistenceException exception) {

        String message = "A database error occurred while processing your request.";

        GenericErrorResponse response = new GenericErrorResponse(ErrorCodes.UNKNOWN_DATABASE_ERROR.getCode(),
                message, LocalDateTime.now());

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RecordAlreadyExistsException.class)
    public ResponseEntity<GenericErrorResponse> handleRecordAlreadyExistsException(RecordAlreadyExistsException exception) {

        GenericErrorResponse response = new GenericErrorResponse(ErrorCodes.MEMBER_EXISTS.getCode(), exception.getMessage(), LocalDateTime.now());

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);

    }

    @ExceptionHandler(RecordNotFoundException.class)
    public ResponseEntity<GenericErrorResponse> handleRecordNotFoundException(RecordNotFoundException exception){

        GenericErrorResponse response = new GenericErrorResponse(ErrorCodes.NOT_FOUND.getCode(), exception.getMessage(), LocalDateTime.now());

        return new ResponseEntity<>(response, HttpStatus.FOUND);
    }

}
