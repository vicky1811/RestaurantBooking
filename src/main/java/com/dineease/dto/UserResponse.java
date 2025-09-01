package com.dineease.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
public class UserResponse {
    public Long id;
    
    public String role;
    public String gender;
    public Integer balance;
	public UserResponse(Long id, String role, String gender,Integer balance) {
		super();
		this.id = id;
		this.role = role;
		this.gender = gender;
		this.balance=balance;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public UserResponse() {
		super();
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Integer getBalance() {
		return balance;
	}
	public void setBalance(Integer balance) {
		this.balance = balance;
	}
    
}