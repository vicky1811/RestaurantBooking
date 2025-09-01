package com.dineease.service;




import com.dineease.dto.LoginRequest;
import com.dineease.dto.UserRequest;
import com.dineease.dto.UserResponse;

public interface UsersService {
    UserResponse create(UserRequest request);
    UserResponse getById(Long id);
    
    void delete(Long id);
    void changePassword(Long id, String currentPassword, String newPassword);
    UserResponse verifyUser(LoginRequest userReq);
    public int deductAmount(Long userId, int amount);
}