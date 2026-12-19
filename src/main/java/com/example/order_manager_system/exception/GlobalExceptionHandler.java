package com.example.order_manager_system.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleOrderNotFound(
        OrderNotFoundException exception) {
            String message = exception.getMessage();
            
            ErrorResponse error = new ErrorResponse(404, message);
            return new ResponseEntity<>(
                error,
                HttpStatus.NOT_FOUND
            );
        }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handlerValidationError(
        MethodArgumentNotValidException exception) {
            
            //Tạo danh sách lưu các lỗi ban đầu rỗng
            List<Map<String, String>> errorList = new ArrayList<>();

            for(FieldError fieldError : exception.getBindingResult().getFieldErrors()){
                Map<String, String> errorMap = new HashMap<>();

                errorMap.put("field", fieldError.getField());
                errorMap.put("message", fieldError.getDefaultMessage());

                errorList.add(errorMap);//add lỗi vào ds
            }
        return ResponseEntity.badRequest().body(errorList);//tạo response có HTTP status là 400 Bad Request
    }
}
