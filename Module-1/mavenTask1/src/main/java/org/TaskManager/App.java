package org.TaskManager;

import org.TaskManager.controller.TaskController;
import org.TaskManager.model.TaskRepository;
import org.TaskManager.view.TaskViewImpl;

public class App
{
    public static void main(String[] args) {
        new TaskController(new TaskRepository(), new TaskViewImpl()).start();
    }
}
