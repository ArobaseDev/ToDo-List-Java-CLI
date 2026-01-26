package com.arodev.todo;

import java.util.UUID;

public class Task {
    private final UUID id;
    private String title;
    private String description;
    private Priority priority ;
    private boolean completed;

    // private static int idCounter = 1;


    /**
     * Constructor for the Task class.
     *
     * @param id          The unique identifier for the task. The ID is generated automatically and is immutable.
     * @param title       The title of the task. Title is not null
     * @param description A brief description of the task.
     */

    /**
     *  Constructor overload for the Task class.
     *
     * @param title       The title of the task. Title is not null
     * @param description A brief description of the task.
     */
    public Task(String title, String description) {
        this(title, description, Priority.LOW);
    }

    public Task(String title, String description, Priority priority) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        this.id = UUID.randomUUID();
        this.title = title;
        this.description = description;
        this.completed = false;
        this.priority = priority;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        this.title = title;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        if (priority == null) {
            throw new IllegalArgumentException("Priority is required");
        }
        this.priority = priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    @Override
    public String toString() {
        return "Task : " +
                "\n id=" + id +
                "\n title='" + title + '\'' +
                "\n description='" + description + '\'' +
                "\n priority=" + priority + " with level " + priority.getLevel() +
                "\n completed=" + completed + "\n";
    }
}
