package com.portfolio.task_manager.controller;

import com.portfolio.task_manager.dto.LoginRequest;
import com.portfolio.task_manager.dto.LoginResponse;
import com.portfolio.task_manager.dto.RegisterResponse;
import com.portfolio.task_manager.model.User;
import com.portfolio.task_manager.repository.UserRepository;
import com.portfolio.task_manager.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;

    public UserController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/auth/register")
    public ResponseEntity<?> registerNewUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if(user.getRole() == null){
            user.setRole(User.Role.USER);
        }
        User saved = userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(RegisterResponse.from(saved));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
        if (request.getUsername() == null || request.getPassword() == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Username and password are required");
        }

        User user = userRepository.findByUsername(request.getUsername());

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }

        String jwt = jwtUtil.generateJwt(user.getUsername(), user.getRole().toString());

        return ResponseEntity.status(HttpStatus.OK).body(LoginResponse.from(user, jwt));
    }
}
