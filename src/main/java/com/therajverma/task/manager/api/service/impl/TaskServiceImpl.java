package com.therajverma.task.manager.api.service.impl;

import com.therajverma.task.manager.api.entity.Task;
import com.therajverma.task.manager.api.repository.TaskRepository;
import com.therajverma.task.manager.api.service.TaskService;
import org.springframework.stereotype.Service;
import com.therajverma.task.manager.api.repository.UserRepository;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Task createTask(Task task) {
        boolean userExists = userRepository.existsByUsername(task.getUsername());

        if (!userExists) {
            throw new RuntimeException("User does not exist");
        }
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    @Override
    public Task updateTask(Long id, Task updatedTask) {
        Task task = getTaskById(id);

        task.setUsername(updatedTask.getUsername());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());

        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public List<Task> getTasksByUsername(String username) {
        return taskRepository.findByUsername(username);
    }
}