package com.alarico.enterprise.task_flow.domain.enums;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum TaskStatus {
    PENDING(1, "PENDING"),
    IN_PROGRESS(2, "IN_PROGRESS"),
    DONE(3, "DONE"),
    CANCELLED(4, "CANCELLED");

    private final Integer number;
    private final String status;

}
