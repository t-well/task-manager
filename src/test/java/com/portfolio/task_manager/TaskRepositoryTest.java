package com.portfolio.task_manager;

import com.portfolio.task_manager.model.Task;
import com.portfolio.task_manager.model.User;
import com.portfolio.task_manager.repository.TaskRepository;
import com.portfolio.task_manager.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TaskRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Test
    public void testSaveAndFindById() {
        User user = new User();
        user.setUsername("Admin");
        user.setRole(User.Role.ADMIN);
        User savedUser = userRepository.save(user);

        Optional<User> userResult = userRepository.findById(savedUser.getId());

        Task task = new Task();
        task.setTitle("Study");
        task.setUser(savedUser);
        Task savedTask = taskRepository.save(task);

        Optional<Task> taskResult = taskRepository.findById(savedTask.getId());

        assertThat(taskResult).isPresent();
        assertThat(taskResult.get().getTitle()).isEqualTo("Study");
    }

    @Test
    public void testUpdateAndFindById() {
        User user = new User();
        user.setUsername("Admin");
        User savedUser = userRepository.save(user);

        Optional<User> userResult = userRepository.findById(savedUser.getId());

        Task task = new Task();
        task.setTitle("Study");
        task.setUser(savedUser);
        Task savedTask = taskRepository.save(task);

        savedTask.setTitle("Cook");
        savedTask = taskRepository.save(task);

        Optional<Task> taskResult = taskRepository.findById(savedTask.getId());

        assertThat(taskResult).isPresent();
        assertThat(taskResult.get().getTitle()).isEqualTo("Cook");
    }

    @Test
    public void testFindAll() {
        User user = new User();
        user.setUsername("Admin");
        User savedUser = userRepository.save(user);

        Optional<User> userResult = userRepository.findById(savedUser.getId());

        Task task = new Task();
        task.setTitle("Study");
        task.setUser(savedUser);
        Task savedTask = taskRepository.save(task);

        Task task2 = new Task();
        task2.setTitle("Cook");
        task2.setUser(savedUser);
        Task savedTask2 = taskRepository.save(task2);


        List<Task> taskResults = taskRepository.findAll();

        assertThat(taskResults).contains(savedTask, savedTask2);
    }

    @Test
    public void testDelete() {
        User user = new User();
        user.setUsername("Admin");
        User savedUser = userRepository.save(user);

        Optional<User> userResult = userRepository.findById(savedUser.getId());

        Task task = new Task();
        task.setTitle("Study");
        task.setUser(savedUser);
        Task savedTask = taskRepository.save(task);

        taskRepository.delete(savedTask);

        Optional<Task> taskResult = taskRepository.findById(savedTask.getId());

        assertThat(taskResult).isNotPresent();
    }

}
