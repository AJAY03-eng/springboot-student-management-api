package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class StudentExceptionHandler 
{
	
	@ExceptionHandler(InvalidIdException.class)
	public ResponseEntity<String> handleException(InvalidIdException e)
	{
		return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		
	}

}
