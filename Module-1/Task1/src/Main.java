import controller.TaskController;
import model.TaskRepository;
import view.TaskViewImpl;

public class Main {
    public static void main(String[] args) {
        new TaskController(new TaskRepository(), new TaskViewImpl()).start();
    }
}
