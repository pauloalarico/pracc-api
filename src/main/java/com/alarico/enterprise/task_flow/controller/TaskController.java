package com.alarico.enterprise.task_flow.controller;

import com.alarico.enterprise.task_flow.dto.request.RegisterNewTaskDTO;
import com.alarico.enterprise.task_flow.dto.request.UpdateTaskDTO;
import com.alarico.enterprise.task_flow.dto.response.TaskAllDataDTO;
import com.alarico.enterprise.task_flow.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskAllDataDTO> createTask(RegisterNewTaskDTO dto,
                                                     UriComponentsBuilder uri) {
        var task = taskService.createNewTask(dto);
        var uriCreated = uri.path("/task/{id}").buildAndExpand(task.getId()).toUri();
        return ResponseEntity.created(uriCreated).body(new TaskAllDataDTO(task));
    }

    @PutMapping
    public ResponseEntity<TaskAllDataDTO> update (UpdateTaskDTO dto) {
        var task = taskService.updateTask(dto);
        return ResponseEntity.ok(new TaskAllDataDTO(task));
    }
}
