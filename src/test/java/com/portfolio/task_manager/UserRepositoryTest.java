package com.portfolio.task_manager;

import com.portfolio.task_manager.model.User;
import com.portfolio.task_manager.repository.TaskRepository;
import com.portfolio.task_manager.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testSaveAndFindById() {
        User user = new User();
        user.setUsername("Admin");
        User saved = userRepository.save(user);

        Optional<User> result = userRepository.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getUsername()).isEqualTo("Admin");
    }

    @Test
    public void testUpdateAndFindById() {
        User user = new User();
        user.setUsername("Admin");
        userRepository.save(user);

        user.setUsername("CEO");
        User saved = userRepository.save(user);

        Optional<User> result = userRepository.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getUsername()).isEqualTo("CEO");
    }

    @Test
    public void testFindAll() {
        User user = new User();
        user.setUsername("Admin");
        User saved = userRepository.save(user);

        List<User> result = userRepository.findAll();

        assertThat(result).contains(saved);
    }

    @Test
    public void testDelete() {
        User user = new User();
        user.setUsername("Admin");
        User saved = userRepository.save(user);

        userRepository.deleteById(user.getId());

        Optional<User> result = userRepository.findById(saved.getId());

        assertThat(result).isNotPresent();
    }
}
