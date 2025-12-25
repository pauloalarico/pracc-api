package com.alarico.enterprise.task_flow.dto.request;

import com.alarico.enterprise.task_flow.domain.enums.TaskPriority;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

public record UpdateTaskDTO(
        @NotNull
        UUID id,
        @Size(min = 3, max = 100)
        String title,
        @Pattern(regexp = "^(?=.*\\d)(.{3,100})$",
                message = "Description gotta be maximum 100 caracters and at least 3. ")
        String description,
        @Future
        LocalDate dueDate,
        TaskPriority priority
) {
}
