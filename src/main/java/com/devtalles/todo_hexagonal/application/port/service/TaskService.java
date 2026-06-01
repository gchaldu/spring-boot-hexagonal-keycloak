package com.devtalles.todo_hexagonal.application.port.service;

import com.devtalles.todo_hexagonal.application.port.in.CreateTaskUseCase;
import com.devtalles.todo_hexagonal.application.port.in.ListTasksUseCase;
import com.devtalles.todo_hexagonal.application.port.out.TaskRepositoryPort;
import com.devtalles.todo_hexagonal.domain.model.Task;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class TaskService implements CreateTaskUseCase, ListTasksUseCase {

    private final TaskRepositoryPort taskRepositoryPort;

    @Override
    public Task create(Task task) {
        return taskRepositoryPort.save(task);
    }

    @Override
    public List<Task> listAll() {
        return taskRepositoryPort.findAll();
    }
}
