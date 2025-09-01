package com.dineease.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dineease.exceptions.InsufficientBalance;
import com.dineease.exceptions.InvalidCredentials;
import com.dineease.exceptions.InvalidPassword;
import com.dineease.exceptions.InvalidUsername;
import com.dineease.exceptions.TableNotFoundException;
import com.dineease.exceptions.UserAlreadyExists;
import com.dineease.exceptions.UserNotFoundException;

@RestControllerAdvice
public class GlobalExceptionalHandler {
	
	@ExceptionHandler(InvalidCredentials.class)
	public ResponseEntity handleInvalidCredentials(InvalidCredentials ex) {
		
		return ResponseEntity.badRequest().build();
		
	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity handleUserNotFoundException(UserNotFoundException ex) {
		
		return ResponseEntity.badRequest().body("Invalid User");
		
	}
	
	@ExceptionHandler(TableNotFoundException.class)
	public ResponseEntity handleTableNotFoundException(TableNotFoundException ex) {
		
		return ResponseEntity.badRequest().body("Invalid Table");
		
	}
	
	@ExceptionHandler(InvalidPassword.class)
	public ResponseEntity handleInvalidPassword(InvalidPassword ex) {
		
		return ResponseEntity.badRequest().body("Invalid Password");
		
	}
	
	@ExceptionHandler(InvalidUsername.class)
	public ResponseEntity handleInvalidUsername(InvalidUsername ex) {
		
		return ResponseEntity.badRequest().body("Invalid Username");
		
	}
	
	@ExceptionHandler(UserAlreadyExists.class)
	public ResponseEntity handleInvalidUsername(UserAlreadyExists ex) {
		
		return ResponseEntity.badRequest().body(ex.getMessage());
		
	}
	
	@ExceptionHandler(InsufficientBalance.class)
	public ResponseEntity handleInsufficientBalance(InsufficientBalance ex) {
		
		return ResponseEntity.badRequest().body(ex.getMessage());
		
	}
	

}
