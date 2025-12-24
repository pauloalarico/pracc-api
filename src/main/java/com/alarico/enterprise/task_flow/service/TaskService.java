package com.alarico.enterprise.task_flow.service;

import com.alarico.enterprise.task_flow.domain.model.Task;
import com.alarico.enterprise.task_flow.dto.request.RegisterNewTaskDTO;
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
}
