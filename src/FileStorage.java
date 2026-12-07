import java.io.*;
import java.util.*;
import java.time.LocalDate;

public class FileStorage {

    public void saveTasks(List<Task> tasks) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("tasks.txt"))) {

            for (Task task : tasks) {

                writer.write(
                    task.getId() + "|" +
                    task.getTitle() + "|" +
                    task.getPriority().name() + "|" +
                    task.getCategory() + "|" +
                    task.isCompleted()
                );

                writer.newLine();
            }

            System.out.println("Tasks saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public List<Task> loadTasks() {

        List<Task> tasks = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader("tasks.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 5) {
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);
                    String title = data[1];
                    Priority priority = Priority.valueOf(data[2]);
                    String category = data[3];

                    if (!data[4].equals("true") &&
                        !data[4].equals("false")) {
                        continue;
                    }

                    boolean completed = Boolean.parseBoolean(data[4]);

                    Task task = new Task(
                        id, title, priority, completed, category
                    );

                    tasks.add(task);

                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid task record skipped.");
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Task file not found. Starting with empty tasks.");

        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }

        return tasks;
    }

    public void saveHabits(List<Habit> habits) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("habits.txt"))) {

            for (Habit habit : habits) {

                writer.write(
                    habit.getName() + "|" +
                    habit.getCurrentStreak() + "|" +
                    (habit.getLastCompletedDate() == null
                        ? ""
                        : habit.getLastCompletedDate().toString())
                );

                writer.newLine();
            }

            System.out.println("Habits saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving habits: " + e.getMessage());
        }
    }

    public List<Habit> loadHabits() {

        List<Habit> habits = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader("habits.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 3 || data[0].isEmpty()) {
                        continue;
                    }

                    String name = data[0];
                    int streak = Integer.parseInt(data[1]);

                    if (streak < 0) {
                        continue;
                    }

                    LocalDate lastDate = data[2].isEmpty()
                        ? null
                        : LocalDate.parse(data[2]);

                    if ((streak == 0 && lastDate != null) ||
                        (streak > 0 && lastDate == null)) {
                        continue;
                    }

                    Habit habit = new Habit(name, streak, lastDate);

                    habits.add(habit);

                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid habit record skipped.");
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Habit file not found. Starting with empty habits.");

        } catch (IOException e) {
            System.out.println("Error loading habits: " + e.getMessage());
        }

        return habits;
    }
}