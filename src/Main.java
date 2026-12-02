import java.util.Scanner;

class Main
{
 public static void main(String args[])
 {
  Scanner sc=new Scanner(System.in);
  TaskList t=new TaskList();
  int ch;
  while(true)
  {
    System.out.println("\n====TaskForage====");
    System.out.println("1.Add Task\n2.List Tasks\n3.Complete Task\n4.Exit");
    System.out.println("Enter Choice");
    ch=sc.nextInt();
    sc.nextLine(); 
    switch(ch)
    {
        case 1:
            System.out.print("Enter task title: ");
            String title=sc.nextLine();


            System.out.print("Enter Priority(High/Medium/Low): ");
            String priority=sc.nextLine();
            t.addTask(title,priority);
            break;
        case 2:
            t.listtasks();
            break;
        case 3:
            System.out.println("Enter id: ");
            int id=sc.nextInt();
            t.completeTask(id);
            break;
        case 4:
            System.out.println("===Thank You===");
            System.exit(0);
    }
  }
 }
}