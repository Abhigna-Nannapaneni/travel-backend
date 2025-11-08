package com.toursandtravel.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.toursandtravel.dto.CommonApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<CommonApiResponse> handleUserNotFoundException(UserNotFoundException ex) {
        return buildErrorResponse(ex.getMessage());
    }

    @ExceptionHandler(UserSaveFailedException.class)
    public ResponseEntity<CommonApiResponse> handleUserRegistrationFailedException(UserSaveFailedException ex) {
        return buildErrorResponse(ex.getMessage());
    }

    @ExceptionHandler(LocationSaveFailedException.class)
    public ResponseEntity<CommonApiResponse> handleLocationSaveFailedException(LocationSaveFailedException ex) {
        return buildErrorResponse(ex.getMessage());
    }

    @ExceptionHandler(TransportSaveFailedException.class)
    public ResponseEntity<CommonApiResponse> handleTransportSaveFailedException(TransportSaveFailedException ex) {
        return buildErrorResponse(ex.getMessage());
    }

    @ExceptionHandler(LodgingSaveFailedException.class)
    public ResponseEntity<CommonApiResponse> handleLodgingSaveFailedException(LodgingSaveFailedException ex) {
        return buildErrorResponse(ex.getMessage());
    }

    // ✅ Central helper method for uniform error response
    private ResponseEntity<CommonApiResponse> buildErrorResponse(String message) {
        CommonApiResponse apiResponse = CommonApiResponse.builder()
                .responseMessage(message)
                .isSuccess(false)
                .build();

        return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
