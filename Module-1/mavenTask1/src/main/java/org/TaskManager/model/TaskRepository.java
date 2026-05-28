package org.TaskManager.model;

import java.util.*;

public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();
    private int counter = 1;

    public void addTask(String title, String desc, int priority) {
        tasks.add(new Task(counter++, title, desc, priority));
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task findById(int id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void sortByPriority() {
        tasks.sort(Comparator.comparingInt(Task::getPriority));
    }
}
