package com.Macchiato.TinyTasks.controller;

import com.Macchiato.TinyTasks.entity.Task;
import com.Macchiato.TinyTasks.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class TaskController {
    
    private final TaskService taskService;
    
    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    
    // GET /api/todos
    @GetMapping
    public List<Task> getAllTodos() {
        return taskService.getAllTasks();
    }
    
    // POST /api/todos
    @PostMapping
    public Map<String, Object> createTodo(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        try {
            String title = request.get("title");
            Task task = taskService.createTask(title);
            response.put("success", true);
            response.put("task", task);
            return response;
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return response;
        }
    }
    
    // PUT /api/todos/{id}/toggle
    @PutMapping("/{id}/toggle")
    public Map<String, Object> toggleTodo(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        try {
            Task task = taskService.toggleTask(id);
            response.put("success", true);
            response.put("task", task);
            return response;
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("error", "Task not found");
            return response;
        }
    }
    
    // DELETE /api/todos/{id}
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteTodo(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        try {
            taskService.deleteTask(id);
            response.put("success", true);
            response.put("message", "Task deleted successfully");
            return response;
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("error", "Task not found");
            return response;
        }
    }
}