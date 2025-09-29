package com.example.todo.controller;

import com.example.todo.model.Task;
import com.example.todo.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    @PostMapping("/toggle/{id}")
    public String toggleTaskStatus(@PathVariable Long id, @RequestParam boolean completed, HttpSession session) {
        com.example.todo.model.User user = (com.example.todo.model.User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        service.toggleTaskStatus(id, completed);
        return "redirect:/tasks";
    }
    @PostMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id, HttpSession session) {
        com.example.todo.model.User user = (com.example.todo.model.User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        service.deleteTask(id);
        return "redirect:/tasks";
    }

    private final TaskService service;
    public TaskController(TaskService service) { this.service = service; }

    // HTML: List tasks
    @GetMapping
    public String listTasks(@RequestParam(value = "category", required = false) String category, Model model, HttpSession session) {
        com.example.todo.model.User user = (com.example.todo.model.User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<Task> tasks;
        if (category != null && !category.isEmpty()) {
            tasks = service.getTasksByUserAndCategory(user, category);
        } else {
            tasks = service.getTasksByUser(user);
        }
        model.addAttribute("tasks", tasks);
        return "list";
    }

    // HTML: Add task form
    @GetMapping("/new")
    public String newTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "form";
    }

    @PostMapping
    public String saveTask(@ModelAttribute @Validated Task task, HttpSession session) {
        com.example.todo.model.User user = (com.example.todo.model.User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        service.addTask(task, user);
        return "redirect:/tasks";
    }
}
