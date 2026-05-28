package org.TaskManager.model;

public class Task {

    private final int id;
    private String title;
    private String description;
    private int priority;
    private boolean completed;

    public Task(int id, String title, String description, int priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getPriority() { return priority; }
    public boolean isCompleted() { return completed; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setPriority(int priority) { this.priority = priority; }
    public void markCompleted() { this.completed = true; }

    @Override
    public String toString() {
        return id + " | " + title +
                " | Priority: " + priority +
                " | Status: " + (completed ? "Completed" : "Pending");
    }
}
