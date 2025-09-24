package com.coditas.bookmanagement.bookmanagement.controller;

import com.coditas.bookmanagement.bookmanagement.dto.UserLoginRequestDto;
import com.coditas.bookmanagement.bookmanagement.dto.UserLoginResponseDto;
import com.coditas.bookmanagement.bookmanagement.dto.UsersCreateRequestDto;
import com.coditas.bookmanagement.bookmanagement.dto.UsersRegisterResponseDto;
import com.coditas.bookmanagement.bookmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UsersController {

    private final UserService userService;

    @Autowired
    public UsersController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UsersRegisterResponseDto> createUser(@RequestBody UsersCreateRequestDto user){
        return userService.createUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDto> loginUser(@RequestBody UserLoginRequestDto user){
        return userService.verify(user);
    }

    @GetMapping("/hello")
    public String testMethod(){
        return "Hello World";
    }
}
