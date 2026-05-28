package org.TaskManager.view;

import org.TaskManager.model.Task;
import java.util.List;
import java.util.Scanner;

public class TaskViewImpl implements TaskView {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void showMenu() {
        System.out.println("\n=== TASK MANAGER ===");
        System.out.println("1. Create Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Mark Task Completed");
        System.out.println("5. Sort by Priority");
        System.out.println("0. Exit");
    }

    @Override
    public int getChoice() {
        System.out.print("Select Option: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // buffer flush
        return choice;
    }

    @Override
    public String input(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine();
    }

    @Override
    public int inputInt(String label) {
        System.out.print(label + ": ");
        int value = scanner.nextInt();
        scanner.nextLine(); // buffer flush
        return value;
    }

    @Override
    public void showTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        tasks.forEach(System.out::println);
    }


    @Override
    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
