package com.Macchiato.TinyTasks.repository;

import com.Macchiato.TinyTasks.entity.Task;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class TaskRepository {
    private final Map<Integer, Task> tasks = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Optional<Task> findById(Integer id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(idGenerator.getAndIncrement());
        }
        tasks.put(task.getId(), task);
        return task;
    }

    public void deleteById(Integer id) {
        tasks.remove(id);
    }

    public boolean existsById(Integer id) {
        return tasks.containsKey(id);
    }
}