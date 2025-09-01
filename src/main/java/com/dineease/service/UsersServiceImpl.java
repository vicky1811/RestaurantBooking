package com.dineease.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dineease.dao.UsersRepo;
import com.dineease.dto.LoginRequest;
import com.dineease.dto.UserMapper;
import com.dineease.dto.UserRequest;
import com.dineease.dto.UserResponse;
import com.dineease.entity.Users;
import com.dineease.exceptions.InsufficientBalance;
import com.dineease.exceptions.InvalidCredentials;
import com.dineease.exceptions.InvalidPassword;
import com.dineease.exceptions.InvalidUsername;
import com.dineease.exceptions.UserAlreadyExists;
import com.dineease.exceptions.UserAlreadyExists;
@Service
@Transactional
public class UsersServiceImpl implements UsersService {
	
	@Autowired
    private  UsersRepo userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public UserResponse create(UserRequest request) {
		// TODO Auto-generated method stub
		if(request.password==null) {
			throw new InvalidPassword("Password should not be null");
		}
		if(request.name==null) {
			throw new InvalidUsername("Username should not be null");
		}
		if(userRepository.findByEmail(request.email).isPresent()) {
			throw new UserAlreadyExists("User Already Exists");
		}
		Users user=UserMapper.toEntity(request);
		String rawPass=user.getPassword();
		String encodedPass=passwordEncoder.encode(rawPass);
		user.setPassword(encodedPass);
		
		userRepository.save(user);
		
		return null;
	}

	@Override
	public UserResponse getById(Long id) {
		Optional<Users> users=userRepository.findById(id);
		if(users.isPresent()) {
			return UserMapper.toResponse(users.get());
		}
		return null;
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void changePassword(Long id, String currentPassword, String newPassword) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UserResponse verifyUser(LoginRequest userReq) {
		Optional<Users>opt=userRepository.findByEmail(userReq.getEmail());
		Boolean result=false;
		if(opt.isPresent()) {
			String rawPass=userReq.getPassword();
			String encodedPass=opt.get().getPassword();
			result=passwordEncoder.matches(rawPass, encodedPass);
			if(result) {return new UserResponse(opt.get().getUserId()
					,opt.get().getRole(),opt.get().getGender(),
					opt.get().getBalance());}
			throw new InvalidCredentials("Invalid Username or Password");
			
		}
		else {
			throw new InvalidCredentials("Invalid Username or Password");
		}
	}
	
	public int deductAmount(Long userId, int amount) {
        Users user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        if (user.getBalance() < amount) {
            throw new InsufficientBalance("Insufficient Balance");
        }
        user.setBalance(user.getBalance() - amount);
        userRepository.save(user);
        return user.getBalance();
    }
    
    
    
}
