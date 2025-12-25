package com.alarico.enterprise.task_flow.service;

import com.alarico.enterprise.task_flow.domain.enums.TaskStatus;
import com.alarico.enterprise.task_flow.domain.model.Task;
import com.alarico.enterprise.task_flow.dto.request.RegisterNewTaskDTO;
import com.alarico.enterprise.task_flow.dto.request.UpdateTaskDTO;
import com.alarico.enterprise.task_flow.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;


    public Task createNewTask(RegisterNewTaskDTO dto) {
        return taskRepository.save(new Task(dto));
    }

    public Task updateTask(UpdateTaskDTO dto) {
        var task = taskRepository.findById(dto.id()).orElseThrow(() -> new RuntimeException("Task not found"));
        if(task.getStatus() == TaskStatus.DONE || task.getStatus() == TaskStatus.CANCELLED) {
            throw new RuntimeException("Task finished or cancelled.");
        }
        task.update(dto);
    }
}
