package com.jsp.job_portal.service;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import jakarta.servlet.ServletException;

@ControllerAdvice
public class MyExceptionHandler {

    @ExceptionHandler(ServletException.class)
    public String handle() {
        return "404.html";
    }
}
