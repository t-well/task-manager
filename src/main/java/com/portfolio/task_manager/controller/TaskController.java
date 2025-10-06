package com.portfolio.task_manager.controller;

import com.portfolio.task_manager.dto.TaskRequest;
import com.portfolio.task_manager.model.Task;
import com.portfolio.task_manager.model.User;
import com.portfolio.task_manager.repository.TaskRepository;
import com.portfolio.task_manager.repository.UserRepository;
import com.portfolio.task_manager.security.JwtUtil;
import com.portfolio.task_manager.service.TaskUtil;
import com.portfolio.task_manager.validation.OnCreate;
import com.portfolio.task_manager.validation.OnUpdate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private TaskRepository taskRepository;
    private JwtUtil jwtUtil;
    private UserRepository userRepository;
    private TaskUtil taskUtil;

    public TaskController(TaskRepository taskRepository, JwtUtil jwtUtil, UserRepository userRepository, TaskUtil taskUtil) {
        this.taskRepository = taskRepository;
        this.jwtUtil = jwtUtil;
        this.taskUtil = taskUtil;
        this.userRepository = userRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTask(@RequestHeader("Authorization") String jwt, @PathVariable(value = "id") Long id){
        Optional<Task> result = taskRepository.findById(id);
        if (taskUtil.validTaskCheck(result, jwt)) {
            return ResponseEntity.status(HttpStatus.OK).body(result.get());
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Task not found or User not authorized to get this task");
        }

    }

    @GetMapping("/")
    public ResponseEntity<?> getTasks(@RequestHeader("Authorization") String jwt){
        User user = userRepository.findByUsername(jwtUtil.getJwtInfo(jwt)[0]);

        return ResponseEntity.status(HttpStatus.OK).body(user.getTasks());
    }

    @PostMapping("/create")
    public ResponseEntity<?> createTask(@RequestHeader("Authorization") String jwt, @Validated(OnCreate.class) @RequestBody TaskRequest taskRequest){
        String[] jwtInfo = jwtUtil.getJwtInfo(jwt);
        Task newTask = new Task();

        newTask.setUser(userRepository.findByUsername(jwtInfo[0]));
        newTask.setTitle(taskRequest.getTitle());
        newTask.setDeadline(taskRequest.getDeadline());
        if (taskRequest.getStatus() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Status cannot be null");
        }
        try {
            Task.Status statusEnum = Task.Status.valueOf(taskRequest.getStatus());
            newTask.setStatus(statusEnum);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status: " + taskRequest.getStatus());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid status value");
        }
        newTask.setDescription(taskRequest.getDescription());
        taskRepository.save(newTask);

        return ResponseEntity.status(HttpStatus.OK).body("SUCCESSFUL");
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateTask(@RequestHeader("Authorization") String jwt, @Validated(OnUpdate.class) @RequestBody TaskRequest taskRequest){
        Optional<Task> result = taskRepository.findById(taskRequest.getId());

        if(!taskUtil.validTaskCheck(result, jwt)) return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body("User is not authorized to modify this element");

        // Retrieve task object
        Task taskToUpdate;
        if(result.isPresent()){
            taskToUpdate = result.get();
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found");
        }

        // Update task
        taskToUpdate.setTitle(taskRequest.getTitle());
        taskToUpdate.setDeadline(taskRequest.getDeadline());
        try {
            Task.Status statusEnum = Task.Status.valueOf(taskRequest.getStatus());
            taskToUpdate.setStatus(statusEnum);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status: " + taskRequest.getStatus());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid status value");
        }
        taskToUpdate.setDescription(taskRequest.getDescription());

        taskRepository.save(taskToUpdate);
        return ResponseEntity.status(HttpStatus.OK).body("SUCCESSFUL");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@RequestHeader("Authorization") String jwt, @PathVariable(value = "id") Long id){
        Optional<Task> result = taskRepository.findById(id);
        if (taskUtil.validTaskCheck(result, jwt)) {
            taskRepository.delete(result.get());
            return ResponseEntity.status(HttpStatus.OK).body("SUCCESSFUL");
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Task not found or User not authorized to delete this task");
        }
    }
}
