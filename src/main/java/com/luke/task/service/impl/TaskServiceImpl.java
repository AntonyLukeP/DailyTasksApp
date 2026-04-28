package com.luke.task.service.impl;

import com.luke.task.Repository.TaskRepository;
import com.luke.task.domain.CreateTaskRequest;
import com.luke.task.domain.UpdateTaskRequest;
import com.luke.task.domain.entity.Task;
import com.luke.task.domain.entity.TaskStatus;
import com.luke.task.exception.TaskNotFoundException;
import com.luke.task.service.TaskService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    public final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }


    @Override
    public Task createTask(CreateTaskRequest request){

        Instant now = Instant.now();

        Task task = new Task(
                null,
                request.title(),
                request.description(),
                request.dueDate(),
                TaskStatus.OPEN,
                request.priority(),
                now,
                now
        );
                return taskRepository.save(task);
    }

    @Override
    public List<Task> listTask() {
        return taskRepository.findAll(
                Sort.by(Sort.Direction.ASC,"created")
        );
    }

    @Override
    public Task updateTask(UUID taskId, UpdateTaskRequest request){
      Task task = taskRepository.findById(taskId)
              .orElseThrow(()-> new TaskNotFoundException(taskId));
      task.setTitle(request.title());
      task.setDescription(request.description());
      task.setDueDate(request.dueDate());
      task.setStatus(request.status());
      task.setPriority(request.priority());
      task.setUpdated(Instant.now());
      return taskRepository.save(task);

    };

    @Override
    public void deleteTask(UUID taskId){
         taskRepository.deleteById(taskId);
    }
}
