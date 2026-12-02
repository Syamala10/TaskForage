import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
class TaskList
{
    private List<Task>tasks;
    private int nextId;
    public TaskList()
    {
        tasks=new ArrayList<>();
        nextId=1;
    }
    public void addTask(String title,String priority)
    {
        Task t=new Task(nextId,title,priority,false);
        tasks.add(t);
        nextId++;
        System.out.println("Task is added Sucessfully");
    }
    public void completeTask(int id)
    {
       for(Task task:tasks)
       {
        if(task.getId()==id)
        {
           if(!task.isCompleted())
           {
            task.markCompleted();
            System.out.println("Task marked as completed");
           }
           else
            System.out.println("Task is already Completed");
           return;
        }
       }
        System.out.println("Task not Found");
           
    }
    public void listtasks()
    {
        if(tasks.isEmpty())
        {
         System.out.println("No task is Available");
         return;
        }
        tasks.sort(Comparator.comparing(Task::isCompleted));
        System.out.println("=====Task List====");
        for(Task t1:tasks)
        {
            String status=t1.isCompleted()?"[DONE]":"[PENDING]";
            
            System.out.println(t1.getId()+" | "+
            t1.getTitle()+" | "+
            t1.getPriority()+" | "+
            status);
        }
        
    }
}