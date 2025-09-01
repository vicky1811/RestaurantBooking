package com.dineease.dto;


import java.time.LocalDate;
public class UserRequest {
    public String name;
    public String email;
    public String password; // plain text input; service will hash
    public String phone;
    public String role;       // optional; default USER if null
    public String gender;   // optional
    public LocalDate dob;   // optional
}
