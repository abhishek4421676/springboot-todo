package com.example.todo.repository;

import com.example.todo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
	java.util.List<Task> findByUser(com.example.todo.model.User user);
	java.util.List<Task> findByUserAndCategory(com.example.todo.model.User user, String category);
}
