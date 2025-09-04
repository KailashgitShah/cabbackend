package com.cab.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalException {

	@ExceptionHandler(UserException.class)
	public ResponseEntity<ErrorDetail> userExceptionHandler(UserException ue,WebRequest req){
		ErrorDetail err= new ErrorDetail(ue.getMessage(), req.getDescription(false), LocalDateTime.now());
		
		
		return new ResponseEntity<ErrorDetail>(err,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(DriverException.class)
	public ResponseEntity<ErrorDetail> DriverExceptionHandler(UserException ue,WebRequest req){
		ErrorDetail err= new ErrorDetail(ue.getMessage(), req.getDescription(false), LocalDateTime.now());
		
		
		return new ResponseEntity<ErrorDetail>(err,HttpStatus.ACCEPTED);
	}
	
	@ExceptionHandler(RideException.class)
	public ResponseEntity<ErrorDetail> RideExceptionHandler(UserException ue,WebRequest req){
		ErrorDetail err= new ErrorDetail(ue.getMessage(), req.getDescription(false), LocalDateTime.now());
		
		
		return new ResponseEntity<ErrorDetail>(err,HttpStatus.ACCEPTED);
	}
}
