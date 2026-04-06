package org.example.todo.service;

import org.example.todo.dto.TaskRequest;
import org.example.todo.exception.TaskNotFoundException;
import org.example.todo.model.Task;
import org.example.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        task.setCreatedAt(LocalDateTime.now());

        return repository.save(task);
    }

    public List<Task> getAllTasks(Boolean completed) {
        List<Task> tasks = repository.findAll();

        if (completed == null) {
            return tasks;
        }

        return tasks.stream()
                .filter(task -> task.isCompleted() == completed)
                .toList();
    }

    public Task getTaskById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task updateTask(Long id, TaskRequest request) {
        Task existingTask = getTaskById(id);

        existingTask.setTitle(request.getTitle());
        existingTask.setDescription(request.getDescription());
        existingTask.setCompleted(request.isCompleted());

        return repository.save(existingTask);
    }

    public void deleteTask(Long id) {
        getTaskById(id);
        repository.deleteById(id);
    }
}