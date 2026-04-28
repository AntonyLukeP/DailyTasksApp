package com.luke.task.mapper;

import com.luke.task.domain.CreateTaskRequest;
import com.luke.task.domain.UpdateTaskRequest;
import com.luke.task.domain.dto.CreateTaskRequestDto;
import com.luke.task.domain.dto.TaskDto;
import com.luke.task.domain.dto.UpdateTaskRequestDto;
import com.luke.task.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);
    UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);
    TaskDto toDto(Task task);
}
