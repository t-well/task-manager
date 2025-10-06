package com.portfolio.task_manager.service;

import com.portfolio.task_manager.model.Task;
import com.portfolio.task_manager.repository.UserRepository;
import com.portfolio.task_manager.security.JwtUtil;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class TaskUtil {

    public JwtUtil jwtUtil;
    public UserRepository userRepository;

    public TaskUtil(JwtUtil jwtUtil, UserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    // Create a function that checks that the GET/UPDATE/DELETE operations are done on valid task(valid task = user is the owner of the task unless he's ADMIN)
    public boolean validTaskCheck(Optional<Task> result, String jwt) {
        String username = jwtUtil.getJwtInfo(jwt)[0];
        return result.isPresent() && result.get().getUser().getUsername().equals(username);
    }
}
