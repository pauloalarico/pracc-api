package com.alarico.enterprise.task_flow.repository;

import com.alarico.enterprise.task_flow.domain.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
}
