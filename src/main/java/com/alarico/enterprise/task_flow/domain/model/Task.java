package com.alarico.enterprise.task_flow.domain.model;

import com.alarico.enterprise.task_flow.domain.enums.TaskPriority;
import com.alarico.enterprise.task_flow.domain.enums.TaskStatus;
import com.alarico.enterprise.task_flow.dto.request.RegisterNewTaskDTO;
import com.alarico.enterprise.task_flow.dto.request.UpdateTaskDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@Table(name = "tskflow_tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "nm_title")
    private String title;
    @Column(name = "nm_description")
    private String description;
    private LocalDate dueDate;
    @Enumerated(EnumType.STRING)
    @Column(name = "cd_status")
    private TaskStatus status;
    @Enumerated(EnumType.STRING)
    @Column(name = "cd_priority")
    private TaskPriority priority;
    @Column(name = "dt_creation")
    private LocalDateTime createdAt;
    @Column(name = "dt_update")
    private LocalDateTime updatedAt;
    @Column(name = "dt_completed")
    private LocalDateTime completedAt;

    public Task(RegisterNewTaskDTO dto) {
        this.title = dto.title();
        this.description = dto.description();
        this.dueDate = dto.dueDate();
        this.status = TaskStatus.PENDING;
        this.priority = getPriority();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
        this.completedAt = null;
    }

    public void update(UpdateTaskDTO dto) {
        if(dto.title() != null) {
            this.title = dto.title();
        }
        
        if(dto.description() != null) {
            this.description = dto.description();
        }

        if(dto.dueDate() != null) {
            this.dueDate = dto.dueDate();
        }

        if(dto.priority() != null) {
            this.priority = dto.priority();
        }
    }
}
