package com.pm.taskmanagement.repositories;

import com.pm.taskmanagement.models.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        tasks.add(new Task(1, "Task 1", "Description 1", "HIGH", 1));
        tasks.add(new Task(2, "Task 2", "Description 2", "LOW", 2));
        tasks.add(new Task(3, "Task 3", "Description 3", "MEDIUM", 3));
        tasks.add(new Task(4, "Task 4", "Description 4", "HIGH", 1));
        tasks.add(new Task(5, "Task 5", "Description 5", "LOW", 2));
        tasks.add(new Task(6, "Task 6", "Description 6", "MEDIUM", 3));
        tasks.add(new Task(7, "Task 7", "Description 7", "HIGH", 1));
        tasks.add(new Task(8, "Task 8", "Description 8", "LOW", 2));
        tasks.add(new Task(9, "Task 9", "Description 9", "MEDIUM", 3));
        tasks.add(new Task(10, "Task 10", "Description 10", "HIGH", 2));
    }

    public List<Task> findAll() {
        return tasks;
    }

    public Task save(Task task) {
        tasks.add(task);
        return task;
    }

    public Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public Task save(int id, Task task) {
        Task oldTask = findById(id);
        if (oldTask == null) {
            return null;
        }

        oldTask.setTitle(task.getTitle());
        oldTask.setDescription(task.getDescription());
        oldTask.setPriority(task.getPriority());
        oldTask.setAssignedTo(task.getAssignedTo());
        return oldTask;
    }

    public Task deleteById(int id) {
        Task task = findById(id);
        if (task == null) {
            return null;
        }
        tasks.remove(task);
        return task;
    }
}