package com.dineease.service;

import com.dineease.dao.UsersRepo;
import com.dineease.dto.LoginRequest;
import com.dineease.dto.UserMapper;
import com.dineease.dto.UserRequest;
import com.dineease.dto.UserResponse;
import com.dineease.entity.Users;
import com.dineease.exceptions.InsufficientBalance;
import com.dineease.exceptions.InvalidCredentials;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsersServiceImplTest {

    @Mock
    private UsersRepo userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsersServiceImpl usersService;

    private Users user;

    @BeforeEach
    void setup() {
        user = new Users();
        user.setUserId(1L);
        user.setName("Senthil");
        user.setEmail("test@gmail.com");
        user.setPassword("encodedPass");
        user.setBalance(3000);
        user.setRole("USER");
        user.setGender("Male");
    }

    @Test
    void testCreateUser_Success() {
        UserRequest request = new UserRequest();
        request.name = "Senthil";
        request.email = "test@gmail.com";
        request.password = "rawPass";

        when(userRepository.findByEmail("test@gmail.com")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("rawPass")).thenReturn("encodedPass");
        when(userRepository.save(any(Users.class))).thenAnswer(inv -> inv.getArgument(0));

        UserResponse resp = usersService.create(request);

        assertNull(resp);
        
    }

    @Test
    void testVerifyUser_Success() {
        LoginRequest req = new LoginRequest();
        req.setEmail("test@gmail.com");
        req.setPassword("rawPass");

        when(userRepository.findByEmail("test@gmail.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("rawPass", "encodedPass")).thenReturn(true);

        UserResponse resp = usersService.verifyUser(req);

        assertNotNull(resp);
        assertEquals(1L, resp.getId());
    }

    @Test
    void testVerifyUser_InvalidCredentials_EmailNotFound() {
        LoginRequest req = new LoginRequest();
        req.setEmail("wrong@gmail.com");
        req.setPassword("rawPass");

        when(userRepository.findByEmail("wrong@gmail.com")).thenReturn(Optional.empty());

        assertThrows(InvalidCredentials.class, () -> usersService.verifyUser(req));
    }

    @Test
    void testVerifyUser_InvalidCredentials_WrongPassword() {
        LoginRequest req = new LoginRequest();
        req.setEmail("test@gmail.com");
        req.setPassword("wrongPass");

        when(userRepository.findByEmail("test@gmail.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongPass", "encodedPass")).thenReturn(false);

        assertThrows(InvalidCredentials.class, () -> usersService.verifyUser(req));
    }

    @Test
    void testDeductAmount_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        int balance = usersService.deductAmount(1L, 1000);

        assertEquals(2000, balance);
        verify(userRepository).save(user);
    }

    @Test
    void testDeductAmount_InsufficientBalance() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        assertThrows(InsufficientBalance.class, () -> usersService.deductAmount(1L, 5000));
    }
}