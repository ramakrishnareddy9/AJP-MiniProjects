package org.TaskManager.view;

import org.TaskManager.model.Task;
import java.util.List;

public interface TaskView {
    void showMenu();
    int getChoice();
    String input(String label);
    int inputInt(String label);
    void showTasks(List<Task> tasks);
    void showMessage(String msg);
}
