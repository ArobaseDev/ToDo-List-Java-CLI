package com.arodev.todo;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Optional;
import java.util.UUID;
import com.arodev.todo.dto.TaskUpdateData;

public class TaskService {
    private List<Task> tasks;

    public TaskService() {
        tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        tasks.add(task);
    }

    public List<Task> getAllTasks() {
        return List.copyOf(tasks);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }

    public void removeTaskById(UUID id) {
        tasks.removeIf(task -> task.getId().equals(id));
    }

    public List<Task> getTasksByPriority(Priority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }

    public List<Task> getTasksByPriorityLevel(int level) {
        return tasks.stream()
                .filter(task -> task.getPriority().getLevel() == level)
                .collect(Collectors.toList());
    }

    public List<Task> findByKeywordInTitle(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
        return List.of();
        }

        String lower = keyword.toLowerCase();

        return tasks.stream()
                .filter(task -> task.getTitle().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public List<Task> getCompletedTasks() {
        return tasks.stream()
                .filter(Task::isCompleted)
                .collect(Collectors.toList());
    }

    public List<Task> getPendingTasks() {
        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .collect(Collectors.toList());
    }

    public Optional<Task> getTaskById(UUID id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    public boolean completeTask(UUID id) {
    return getTaskById(id)
            .map(task -> {
                task.markCompleted();
                return true;
            })
            .orElse(false);
    }

    public boolean updateTask(UUID taskId, TaskUpdateData data) {
        return getTaskById(taskId)
                .map(existingTask -> {
                    existingTask.setTitle(data.getTitle());
                    existingTask.setDescription(data.getDescription());
                    existingTask.setPriority(data.getPriority());
                    return true;
                })
                .orElse(false);
    }


    public Task createTask(String title, String description) {
        Task task = new Task(title, description);
        addTask(task);
        return task;
    }
}