package com.portfolio.task_manager.dto;

import com.portfolio.task_manager.model.User;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import com.portfolio.task_manager.validation.OnCreate;
import com.portfolio.task_manager.validation.OnUpdate;

@Data
public class TaskRequest{
    @NotNull(message = "Id is required for update", groups = OnUpdate.class)
    private Long id;
    private User user;
    @NotNull(message = "Title cannot be null", groups = OnCreate.class)
    private String title;
    @NotNull(message = "Description cannot be null", groups = OnCreate.class)
    private String description;
    @NotNull(message = "Deadline cannot be null", groups = OnCreate.class)
    private Integer deadline;
    @NotNull(message = "Status cannot be null", groups = OnCreate.class)
    private String status;
}