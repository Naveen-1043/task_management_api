package com.therajverma.task.manager.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.therajverma.task.manager.api.entity.Task;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByUsername(String username);
}
