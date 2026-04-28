package com.luke.task.domain.dto;

import com.luke.task.domain.entity.TaskPriority;
import com.luke.task.domain.entity.TaskStatus;

import java.time.LocalDate;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status

) {
}
