import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Habit {

    private String name;
    private int currentStreak;
    private LocalDate lastCompletedDate;

    public Habit(String name) {
        this.name = name;
        this.currentStreak = 0;
        this.lastCompletedDate = null;
    }

    public Habit(String name, int currentStreak,LocalDate lastCompletedDate) {

        this.name = name;
        this.currentStreak = currentStreak;
        this.lastCompletedDate = lastCompletedDate;
    }

    public String getName() {
        return name;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public LocalDate getLastCompletedDate() {
        return lastCompletedDate;
    }

    public void markDoneToday() {

        LocalDate today = LocalDate.now();

        if (lastCompletedDate == null) {

            currentStreak = 1;

        } else {

            long days = ChronoUnit.DAYS.between(lastCompletedDate, today);

            if (days == 0) {
                System.out.println("Habit already completed today!");
                return;
            } else if (days == 1) {
                currentStreak++;
            } else if (days > 1) {
                currentStreak = 1;
            } else {
                System.out.println("Invalid completion date!");
                return;
            }
        }
        lastCompletedDate = today;

        System.out.println("Habit completed! Current streak: " + currentStreak);
    }
}