public class Task {

    private int id;
    private String title;
    private Priority priority;
    private String category;
    private boolean completed;

    public Task(int id, String title, Priority priority,boolean completed, String category) {

        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = completed;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Priority getPriority() {
        return priority;
    }

    public boolean getCompleted() {
        return completed;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getCategory() {
        return category;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void markCompleted() {
        this.completed = true;
    }
}