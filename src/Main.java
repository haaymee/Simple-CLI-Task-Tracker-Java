public class Main {
    public static void main(String[] args)
    {
        TaskManager taskManager = new TaskManager();

        taskManager.ShowAllTasksByStatus(TaskStatus.TODO);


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
