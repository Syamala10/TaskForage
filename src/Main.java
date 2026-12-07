import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskList taskList = new TaskList();
        HabitTracker habitTracker = new HabitTracker();
        FileStorage storage = new FileStorage();

        List<Task> savedTasks = storage.loadTasks();
        List<Habit> savedHabits = storage.loadHabits();

        taskList.loadAllTasks(savedTasks);
        habitTracker.loadAllHabits(savedHabits);

        int choice = 0;

        do {
            System.out.println("\n===== TASKFORAGE =====");
            System.out.println("1. Add Task");
            System.out.println("2. List Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Add Habit");
            System.out.println("5. List Habits");
            System.out.println("6. Mark Habit as Done Today");
            System.out.println("7. Filter Tasks by Category");
            System.out.println("8. Filter Tasks by Priority");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();

                    System.out.println("Select Priority:");
                    System.out.println("1. LOW");
                    System.out.println("2. MEDIUM");
                    System.out.println("3. HIGH");

                    int priorityChoice = sc.nextInt();
                    sc.nextLine();

                    Priority priority = null;

                    switch (priorityChoice) {
                        case 1:
                            priority = Priority.LOW;
                            break;
                        case 2:
                            priority = Priority.MEDIUM;
                            break;
                        case 3:
                            priority = Priority.HIGH;
                            break;
                        default:
                            System.out.println("Invalid priority!");
                    }

                    if (priority == null) {
                        break;
                    }

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    taskList.addTask(title, priority, category);
                    break;

                case 2:

                    taskList.listTasks();
                    break;

                case 3:

                    System.out.print("Enter task ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    taskList.completeTask(id);
                    break;

                case 4:

                    System.out.print("Enter habit name: ");
                    String habitName = sc.nextLine();

                    habitTracker.addHabit(habitName);
                    break;

                case 5:

                    habitTracker.listHabits();
                    break;

                case 6:

                    System.out.print("Enter habit name: ");
                    String name = sc.nextLine();

                    habitTracker.markHabitDone(name);
                    break;

                case 7:

                    System.out.print("Enter category to filter: ");
                    String filterCategory = sc.nextLine();

                    taskList.filterByCategory(filterCategory);
                    break;

                case 8:

                    System.out.println("Select Priority:");
                    System.out.println("1. LOW");
                    System.out.println("2. MEDIUM");
                    System.out.println("3. HIGH");

                    int filterChoice = sc.nextInt();
                    sc.nextLine();

                    Priority filterPriority = null;

                    switch (filterChoice) {
                        case 1:
                            filterPriority = Priority.LOW;
                            break;
                        case 2:
                            filterPriority = Priority.MEDIUM;
                            break;
                        case 3:
                            filterPriority = Priority.HIGH;
                            break;
                        default:
                            System.out.println("Invalid priority!");
                    }

                    if (filterPriority != null) {
                        taskList.filterByPriority(filterPriority);
                    }

                    break;

                case 9:

                    storage.saveTasks(taskList.getAllTasks());
                    storage.saveHabits(habitTracker.getAllHabits());

                    System.out.println("Exiting TaskForage...");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}