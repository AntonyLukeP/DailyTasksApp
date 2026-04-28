package com.luke.task.domain;

import com.luke.task.domain.entity.TaskPriority;
import com.luke.task.domain.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority
) {
}
