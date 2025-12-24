package com.alarico.enterprise.task_flow.domain.enums;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum TaskPriority {
    LOW(1, "LOW"),
    MEDIUM(2,"MEDIUM"),
    HIGH(3, "HIGH");

    private final Integer prioritySize;
    private final String priorityTaskName;
}
