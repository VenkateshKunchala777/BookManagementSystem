package com.Kunchala.BookManagementSystem.Advice;

import com.Kunchala.BookManagementSystem.Exception.ResourceNotFoundException;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> ResourceNotFoundHandler(ResourceNotFoundException exception) {
        ApiError er=ApiError.builder().
                 msg(exception.getLocalizedMessage())
                .status(HttpStatus.NOT_FOUND)
                .build();

        return buildErrorResponseEntity(er);
    }

    private ResponseEntity<ApiResponse> buildErrorResponseEntity(ApiError er) {
         return new ResponseEntity<>(new ApiResponse(er),er.getStatus());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ApiResponse> handler(MethodArgumentNotValidException exception) {
            List<String> er=exception.getBindingResult().getAllErrors().stream().map(objectError -> objectError.getDefaultMessage()).collect(Collectors.toList());
            ApiError ers=ApiError.builder()
                    .msg("Input Validation Failed!!")
                    .status(HttpStatus.BAD_REQUEST)
                    .subError(er)
                    .build();
            return buildErrorResponseEntity(ers);
        }

}
