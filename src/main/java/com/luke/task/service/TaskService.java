package com.luke.task.service;

import com.luke.task.domain.CreateTaskRequest;
import com.luke.task.domain.UpdateTaskRequest;
import com.luke.task.domain.entity.Task;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    Task createTask(CreateTaskRequest request);
    List<Task> listTask();
    Task updateTask(UUID taskId, UpdateTaskRequest request);
    void deleteTask(UUID taskId);
}
