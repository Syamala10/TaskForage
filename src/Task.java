class Task
{
    private int id;
    private String title;
    private String priority;
    private boolean completed;

    Task(){

    }
    public Task(int id,String title, String priority,boolean completed)
    {
        this.id=id;
        this.title=title;
        this.priority=priority;
        this.completed=completed;
    }
    public int getId()
    {
        return id;
    }
    public String getTitle()
    {
        return title;
    }
    public String getPriority()
    {
        return priority;
    }
    public boolean getCompleted()
    {
        return completed;
    }
    public void setTitle(String title)
    {
        this.title=title;
    }
    public void setPriority(String priority)
    {
        this.priority=priority;
    }
    public void setCompleted(boolean completed)
    {
        this.completed=completed;
    }
    public void markCompleted()
    {
        this.completed=true;
    }
    public boolean isCompleted()
    {
        return completed;
    }
}