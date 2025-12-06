package com.taskmanager;

import java.time.LocalDate;
/**
 * Represents a single task in the task manager system.
 */
public class Task {

    private int id;
    private String description;
    private LocalDate dueDate;
    private String tag;
    private boolean completed;

    // Constructor for existing tasks (ID already known)
    public Task(int id, String description, LocalDate dueDate, String tag, boolean completed) {
        this.id = id;
        this.description = description;
        this.dueDate = dueDate;
        this.tag = tag;
        this.completed = completed;
    }

    // Constructor for new tasks (no ID yet)
    public Task(String description, LocalDate dueDate, String tag, boolean completed) {
        this(-1, description, dueDate, tag, completed);
    }

    // --- Getters ---
    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getTag() {
        return tag;
    }

    public boolean isCompleted() {
        return completed;
    }

    // --- Setters ---
    public void setId(int id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // --- For printing ---
    @Override
    public String toString() {
        return "Task {" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", dueDate=" + dueDate +
                ", tag='" + tag + '\'' +
                ", completed=" + completed +
                '}';
    }
}
