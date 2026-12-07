import java.util.List;
import java.util.ArrayList;

public class HabitTracker {

    private List<Habit> habits;

    public HabitTracker() {
        habits = new ArrayList<>();
    }

    public void addHabit(String name) {

        Habit habit = new Habit(name);
        habits.add(habit);

        System.out.println("Habit added successfully!");
    }

    public void markHabitDone(String name) {

        for (Habit habit : habits) {

            if (habit.getName().equalsIgnoreCase(name)) {

                habit.markDoneToday();
                return;
            }
        }

        System.out.println("Habit not found!");
    }

    public void listHabits() {

        if (habits.isEmpty()) {
            System.out.println("No habits available.");
            return;
        }

        System.out.println("===== HABIT TRACKER =====");

        for (Habit habit : habits) {

            System.out.println(
                habit.getName() + " | Streak: " +
                habit.getCurrentStreak() + " days"
            );
        }
    }

    public List<Habit> getAllHabits() {
        return habits;
    }

    public void loadAllHabits(List<Habit> savedHabits) {

        habits.clear();
        habits.addAll(savedHabits);

        System.out.println("Habits loaded successfully!");
    }
}