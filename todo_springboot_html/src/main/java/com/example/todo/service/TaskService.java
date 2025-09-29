package com.example.todo.service;

import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
    public void toggleTaskStatus(Long id, boolean completed) {
        Task task = repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        task.setCompleted(completed);
        repository.save(task);
    }
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getTasksByUser(com.example.todo.model.User user) {
        return repository.findByUser(user);
    }
    public List<Task> getTasksByUserAndCategory(com.example.todo.model.User user, String category) {
        return repository.findByUserAndCategory(user, category);
    }
    public Task addTask(Task task, com.example.todo.model.User user) {
        task.setUser(user);
        return repository.save(task);
    }
    public Task updateTask(Long id, Task task) {
        Task existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
    existing.setDueDateTime(task.getDueDateTime());
        existing.setCompleted(task.isCompleted());
    existing.setPriority(task.getPriority());
    existing.setCategory(task.getCategory());
    return repository.save(existing);
    }
    public void deleteTask(Long id) { repository.deleteById(id); }
}
