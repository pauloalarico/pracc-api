package com.alarico.enterprise.task_flow.dto.response;

import com.alarico.enterprise.task_flow.domain.enums.TaskPriority;
import com.alarico.enterprise.task_flow.domain.enums.TaskStatus;
import com.alarico.enterprise.task_flow.domain.model.Task;

import java.time.LocalDate;

public record TaskAllDataDTO(
        String title,
        String description,
        LocalDate dueDate,
        TaskStatus taskStatus,
        TaskPriority taskPriority
) {
    public TaskAllDataDTO(Task task) {
        this(task.getTitle(), task.getDescription(), task.getDueDate(), task.getStatus(), task.getPriority());
    }
}
