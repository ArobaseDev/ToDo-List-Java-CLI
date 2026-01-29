package com.arodev.todo.dto;

import com.arodev.todo.Priority;

public class TaskUpdateData {

    private String title;
    private String description;
    private Priority priority;

    // constructeur vide (OBLIGATOIRE dans ton cas)
    public TaskUpdateData() {
    }

    // getters
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    // setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }
}
