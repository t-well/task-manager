package com.portfolio.task_manager.dto;

import com.portfolio.task_manager.model.User;
import lombok.Data;

@Data
public class RegisterResponse {
    private Long id;
    private String username;
    private String role;

    public static RegisterResponse from(User user) {
        RegisterResponse res = new RegisterResponse();
        res.setId(user.getId());
        res.setUsername(user.getUsername());
        res.setRole(user.getRole().name());
        return res;
    }
}