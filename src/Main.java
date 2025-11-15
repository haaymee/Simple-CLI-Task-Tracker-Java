import java.util.ArrayList;

public class Main {
    static void main(String[] args)
    {
        if (args.length == 0)
        {
            System.out.println("No arguments provided");
            return;
        }

        Task task = new Task(args[0]);
        System.out.println(task.toString());

        task.EditTitle("Do Homework");
        System.out.println(task.toString());

        task.EditStatus(TaskStatus.DONE);
        System.out.println(task.toString());


//
//        switch (args[0])
//        {
//            case "add":
//                System.out.println("Should add new task");
//                break;
//            case "update":
//                System.out.println("Should update task");
//                break;
//            case "delete":
//                System.out.println("Should delete task");
//                break;
//            case "list":
//                System.out.println("Should list all saved tasks");
//                break;
//            default:
//                System.out.println("No valid arguments provided for task tracker");
//                return;
//        }
    }
}
