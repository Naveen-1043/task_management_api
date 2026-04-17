package com.therajverma.task.manager.api.service;

import com.therajverma.task.manager.api.entity.Task;

import java.util.List;

public interface TaskService {

    Task createTask(Task task);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);
    List<Task> getTasksByUsername(String username);
}