package com.dineease.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dineease.dao.UsersRepo;
import com.dineease.dto.LoginRequest;
import com.dineease.dto.UserRequest;
import com.dineease.dto.UserResponse;
import com.dineease.entity.Users;
import com.dineease.service.UsersService;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    private final GlobalExceptionalHandler globalExceptionalHandler;
	
	@Autowired
	UsersService userService;
	
	@Autowired
	UsersRepo userRepository;

    UserController(GlobalExceptionalHandler globalExceptionalHandler) {
        this.globalExceptionalHandler = globalExceptionalHandler;
    }
	
	@PostMapping("/add")
	public ResponseEntity addUser(@RequestBody UserRequest userReq) {
		
		 userService.create(userReq);
		 return ResponseEntity.ok("User Created");
	}
	
	@PostMapping("/{id}")
	public UserResponse getUser(@PathVariable Long id) {
		
		return userService.getById(id);
	}
	
	@PostMapping("/verify")
	public ResponseEntity<UserResponse> verifyUser(@RequestBody LoginRequest userReq) {
		return new ResponseEntity(userService.verifyUser(userReq),HttpStatusCode.valueOf(200));
	
		
	}
	
	@GetMapping("/pay/{id}/{amount}")
	public ResponseEntity reducePayment(@PathVariable Long id,@PathVariable Integer amount) {
		userService.deductAmount(id, amount);
		return ResponseEntity.ok().build();
	}
	
	@GetMapping("/wallet/{userId}")
    public ResponseEntity<?> getBalance(@PathVariable Long userId) {
        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return ResponseEntity.ok(Map.of("balance", user.getBalance()));
    }
	

}
