package org.TaskManager.controller;

import org.TaskManager.model.Task;
import org.TaskManager.model.TaskRepository;
import org.TaskManager.view.TaskView;

public class TaskController {

    private final TaskRepository repo;
    private final TaskView view;

    public TaskController(TaskRepository repo, TaskView view) {
        this.repo = repo;
        this.view = view;
    }

    public void start() {
        while (true) {
            view.showMenu();
            int choice = view.getChoice();

            switch (choice) {
                case 0 -> {
                    view.showMessage("System shutdown.");
                    return;
                }
                case 1 -> createTask();
                case 2 -> view.showTasks(repo.getAllTasks());
                case 3 -> updateTask();
                case 4 -> completeTask();
                case 5 -> {
                    repo.sortByPriority();
                    view.showMessage("Tasks sorted by priority.");
                }
                default -> view.showMessage("Invalid input.");
            }
        }
    }

    private void createTask() {
        String title = view.input("Title");
        String desc = view.input("Description");
        int priority = view.inputInt("Priority");
        repo.addTask(title, desc, priority);
        view.showMessage("Task created.");
    }

    private void updateTask() {
        int id = view.inputInt("Task ID");
        Task task = repo.findById(id);

        if (task == null) {
            view.showMessage("Task not found.");
            return;
        }

        task.setTitle(view.input("New Title"));
        task.setDescription(view.input("New Description"));
        task.setPriority(view.inputInt("New Priority"));
        view.showMessage("Task updated.");
    }

    private void completeTask() {
        int id = view.inputInt("Task ID");
        Task task = repo.findById(id);

        if (task != null) {
            task.markCompleted();
            view.showMessage("Task marked complete.");
        } else {
            view.showMessage("Task not found.");
        }
    }
}
