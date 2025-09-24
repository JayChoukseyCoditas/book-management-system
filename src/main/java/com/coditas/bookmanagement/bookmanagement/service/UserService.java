package com.coditas.bookmanagement.bookmanagement.service;

import com.coditas.bookmanagement.bookmanagement.dto.UserLoginRequestDto;
import com.coditas.bookmanagement.bookmanagement.dto.UserLoginResponseDto;
import com.coditas.bookmanagement.bookmanagement.dto.UsersCreateRequestDto;
import com.coditas.bookmanagement.bookmanagement.dto.UsersRegisterResponseDto;
import com.coditas.bookmanagement.bookmanagement.entity.Users;
import com.coditas.bookmanagement.bookmanagement.repository.UsersRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UsersRepository usersRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    @Autowired
    public UserService(UsersRepository usersRepository,
                       BCryptPasswordEncoder passwordEncoder,
                       AuthenticationManager authManager,
                       JwtService jwtService) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public ResponseEntity<UsersRegisterResponseDto> createUser(UsersCreateRequestDto user){
        Users newUser = Users.builder()
                .name(user.getName())
                .email(user.getEmail())
                .password(passwordEncoder.encode(user.getPassword()))
                .build();

        Users savedUser = usersRepository.save(newUser);

        UsersRegisterResponseDto responseDto = UsersRegisterResponseDto.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    public ResponseEntity<UserLoginResponseDto> verify(UserLoginRequestDto user){
        Authentication authentication =
                authManager.authenticate(new UsernamePasswordAuthenticationToken(
                        user.getEmail(), user.getPassword())
                );

        String jwtToken = "";
        if(authentication.isAuthenticated()){
            jwtToken = jwtService.generateToken(user.getEmail());
        }

        Users savedUser = usersRepository.findByEmail(user.getEmail());

        UserLoginResponseDto userLoginResponseDto = UserLoginResponseDto.builder()
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .jwt(jwtToken)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(userLoginResponseDto);
    }
}
