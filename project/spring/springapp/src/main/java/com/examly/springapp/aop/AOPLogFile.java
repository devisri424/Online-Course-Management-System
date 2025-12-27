package com.examly.springapp.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
@Aspect
@Component
public class AOPLogFile {
    
    @Autowired
    private HttpServletRequest request;

    // This will run BEFORE every StudentController method
    @Before("execution(* com.examly.springapp.controller.StudentController.*(..))")
    public void studentSecurityCheck() {

        String apiKey = request.getHeader("X-API-KEY");

        if (apiKey == null || !apiKey.equals("123")) {
            throw new RuntimeException("Unauthorized Student Access");
        }
    }
    
}
