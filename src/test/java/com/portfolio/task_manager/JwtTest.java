package com.portfolio.task_manager;

import com.portfolio.task_manager.security.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class JwtTest {

    @Autowired
    JwtUtil jwtUtil;

    @Test
    public void jwtTest() {
        String token = jwtUtil.generateJwt("testUser", "USER");
        Optional<String> result = jwtUtil.parseJwt(token);
        assertThat(result).isPresent();
        String[] data = result.get().split(";");
        String username = data[0];
        String role = data[1];
        assertThat(username).isEqualTo("testUser");
        assertThat(role).isEqualTo("USER");
    }
}
