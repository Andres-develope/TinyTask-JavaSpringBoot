package com.Macchiato.TinyTasks.service;

import com.Macchiato.TinyTasks.entity.Task;
import com.Macchiato.TinyTasks.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // GET /api/todos - devuelve la lista de tareas
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // POST /api/todos - crea una nueva tarea
    public Task createTask(String title) {
        if (title == null || title.trim().length() < 3) {
            throw new IllegalArgumentException("Title is required and must be at least 3 characters");
        }

        Task task = new Task(title.trim());
        return taskRepository.save(task);
    }

    // PUT /api/todos/{id}/toggle - alterna el estado done
    public Task toggleTask(Integer id) {
        Optional<Task> taskOptional = taskRepository.findById(id);
        if (taskOptional.isEmpty()) {
            throw new IllegalArgumentException("Task not found");
        }

        Task task = taskOptional.get();
        task.toggle();
        return taskRepository.save(task);
    }

    // DELETE /api/todos/{id} - elimina una tarea
    public void deleteTask(Integer id) {
        if (!taskRepository.existsById(id)) {
            throw new IllegalArgumentException("Task not found");
        }

        taskRepository.deleteById(id);
    }
}
