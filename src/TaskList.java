import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class TaskList {

    private List<Task> tasks;
    private int nextId;

    public TaskList() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    public void addTask(String title, Priority priority, String category) {

        Task task = new Task(nextId, title, priority, false, category);

        tasks.add(task);
        nextId++;

        System.out.println("Task added successfully!");
    }

    public void completeTask(int id) {

        for (Task task : tasks) {

            if (task.getId() == id) {

                if (!task.isCompleted()) {
                    task.markCompleted();
                    System.out.println("Task marked as completed!");
                } else {
                    System.out.println("Task is already completed!");
                }

                return;
            }
        }

        System.out.println("Task not found!");
    }

    public void listTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        tasks.sort(Comparator.comparing(Task::isCompleted));

        System.out.println("===== TASK LIST =====");

        for (Task task : tasks) {

            String status = task.isCompleted() ? "[DONE]" : "[PENDING]";

            System.out.println(
                task.getId() + " | " +
                task.getTitle() + " | " +
                task.getPriority() + " | " +
                task.getCategory() + " | " +
                status
            );
        }
    }

    public void filterByCategory(String category) {

        boolean found = false;

        for (Task task : tasks) {

            if (task.getCategory().equalsIgnoreCase(category)) {

                System.out.println(
                    task.getId() + " | " +
                    task.getTitle() + " | " +
                    task.getPriority() + " | " +
                    task.getCategory()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks found in this category.");
        }
    }

    public void filterByPriority(Priority priority) {

        boolean found = false;

        for (Task task : tasks) {

            if (task.getPriority() == priority) {

                System.out.println(
                    task.getId() + " | " +
                    task.getTitle() + " | " +
                    task.getPriority() + " | " +
                    task.getCategory()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks found with this priority.");
        }
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public void loadAllTasks(List<Task> savedTasks) {

        tasks.clear();
        tasks.addAll(savedTasks);

        nextId = 1;

        for (Task task : tasks) {

            if (task.getId() >= nextId) {
                nextId = task.getId() + 1;
            }
        }

        System.out.println("Tasks loaded successfully!");
    }
}