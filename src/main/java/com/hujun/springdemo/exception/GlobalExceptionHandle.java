package com.hujun.springdemo.exception;


import com.hujun.springdemo.pojo.ResponseMessage;
import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice //统一处理异常
public class GlobalExceptionHandle {

    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandle.class);

    @ExceptionHandler(Exception.class)
    public ResponseMessage handleException(Exception exception, HttpServletRequest request) {
        logger.error("-----------------------Exception"+exception.getMessage(), exception);
        return new ResponseMessage(500,exception.getMessage(),null);
    }

//    @ExceptionHandler(value = UserNotFoundException.class)
//    public ResponseEntity<ResponseMessage> handleException(Exception exception) {
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(502,"未找到",null));
//    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseMessage handleException(Exception exception) {
        logger.error("----------------------UserNotFoundException"+exception.getMessage(), exception);
        return new ResponseMessage(501,exception.getMessage(),null);
    }

}
