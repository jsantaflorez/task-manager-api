package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskDTO;

import java.util.List;
import java.util.Optional;

public interface TaskService {
    List<TaskDTO> getAllTasks();
    Optional<TaskDTO> getTaskById(Long id);
    TaskDTO saveTask(TaskDTO taskDTO);
    void deleteTask(Long id);
}
