package com.luke.task.mapper.impl;

import com.luke.task.domain.CreateTaskRequest;
import com.luke.task.domain.UpdateTaskRequest;
import com.luke.task.domain.dto.CreateTaskRequestDto;
import com.luke.task.domain.dto.TaskDto;
import com.luke.task.domain.dto.UpdateTaskRequestDto;
import com.luke.task.domain.entity.Task;
import com.luke.task.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public CreateTaskRequest fromDto(CreateTaskRequestDto dto) {

        return new CreateTaskRequest(
                dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.priority()
        );

    }

    @Override
    public UpdateTaskRequest fromDto(UpdateTaskRequestDto dto) {
        return new UpdateTaskRequest(
                dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.status(),
                dto.priority()
        );
    }

    ;

    @Override
    public TaskDto toDto(Task task){
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus()
        );
    }


}
