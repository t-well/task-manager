package com.portfolio.task_manager.dto;

import com.portfolio.task_manager.model.User;
import lombok.Data;

@Data
public class LoginResponse {
    private Long id;
    private String username;
    private String jwt;

    public static LoginResponse from(User user, String jwt) {
        LoginResponse res = new LoginResponse();
        res.setId(user.getId());
        res.setUsername(user.getUsername());
        res.setJwt(jwt);
        return res;
    }
}
