package com.dineease.dto;

import com.dineease.entity.Users;

public final class UserMapper {
    private UserMapper() {}
    public static Users toEntity(UserRequest req) {
        Users u = new Users();
        u.setName(req.name);
        u.setEmail(req.email);
        u.setPassword(req.password); // Will be encoded in service
        u.setPhone(req.phone);
        if (req.role != null) u.setRole(req.role);
        if (req.gender != null) u.setGender(req.gender);
        if (req.dob != null) u.setDob(req.dob);
        return u;
    }
    
    public static UserResponse toResponse(Users u) {
        UserResponse r = new UserResponse();
        r.id = u.getUserId();
       
        r.role = u.getRole();
        r.gender = u.getGender();
       
        return r;
    }
}
