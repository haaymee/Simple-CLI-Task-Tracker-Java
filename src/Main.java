public class Main {
    public static void main(String[] args)
    {
        if (args.length == 0)
        {
            System.out.println("\nNo arguments provided (e.g. add, update, delete, mark, list\n");
            return;
        }

        TaskManager taskManager = new TaskManager();
        switch (args[0])
        {
            case "add":
                HandleTaskAdding(args, taskManager);
                break;
            case "update":
                HandleTaskUpdateTitle(args, taskManager);
                break;
            case "delete":
                HandleTaskDeletion(args, taskManager);
                break;
            case "mark":
                HandleTaskUpdateStatus(args, taskManager);
                break;
            case "list":
                HandleTaskListing(args, taskManager);
                break;
            default:
                System.out.println("\nNo valid argument for tracker (use add, update, delete, mark, list)\n");
                break;
        }

        taskManager.SerializeTasks();
    }
    
    public static void HandleTaskAdding(String[] args, TaskManager taskManager)
    {
        if (args.length != 2)
        {
            System.out.println("\nCannot add task. Make sure arguments are formatted as \"add task-title\"\n");
            return;
        }

        taskManager.AddTask(args[1]);
    }

    public static void HandleTaskUpdateTitle(String[] args, TaskManager taskManager)
    {
        if (args.length != 3)
        {
            System.out.println("\nCannot update task. Make sure arguments are formatted as \"update task-id new-task-title\"\n");
            return;
        }

        try {
            int taskId = Integer.parseInt(args[1]);
            taskManager.UpdateTaskTitle(taskId, args[2]);
        } catch (NumberFormatException e) {
            System.out.println("Cannot update task. Second argument is not of type int.\nEnter a valid task Id to update task");
        }
    }

    public static void HandleTaskListing(String[] args, TaskManager taskManager)
    {
        if (args.length > 2)
        {
            System.out.println("\nCannot list tasks. Make sure arguments are formatted as \"list task-status\"\n");
            return;
        }

        if (args.length == 1)
        {
            taskManager.ShowAllSavedTasks();
            return;
        }

        if (args.length == 2)
        {
            switch (args[1]) {
                case "todo" -> taskManager.ShowAllTasksByStatus(TaskStatus.TODO);
                case "in-progress" -> taskManager.ShowAllTasksByStatus(TaskStatus.IN_PROGRESS);
                case "done" -> taskManager.ShowAllTasksByStatus(TaskStatus.DONE);
                default -> System.out.printf("\n%s is not a valid task status. Valid task statuses are (todo, in-progress, done)\n", args[1]);
            }
        }
    }

    public static void HandleTaskUpdateStatus(String[] args, TaskManager taskManager)
    {
        if (args.length != 3)
        {
            System.out.println("\nCannot update task status. Make sure arguments are formatted as \"mark task-id new-task-status\"\n");
            return;
        }

        try {
            int taskId = Integer.parseInt(args[1]);

            TaskStatus newStatus = switch (args[2]) {
                case "todo" -> TaskStatus.TODO;
                case "in-progress" -> TaskStatus.IN_PROGRESS;
                case "done" -> TaskStatus.DONE;
                default -> throw new NumberFormatException();
            };

            taskManager.UpdateTaskStatus(taskId, newStatus);
        } catch (NumberFormatException e) {
            System.out.println("\nCannot update task status. Make sure arguments are formatted as \"mark task-id new-task-status\"\n");
        }
    }

    public static void HandleTaskDeletion(String[] args, TaskManager taskManager)
    {
        if (args.length != 2)
        {
            System.out.println("\nCannot delete task. Make sure arguments are formatted as \"delete task-id\"\n");
            return;
        }

        try {
            int taskId = Integer.parseInt(args[1]);
            taskManager.DeleteTaskById(taskId);
        } catch (NumberFormatException e) {
            System.out.println("\nCannot delete task. Make sure arguments are formatted as \"delete task-id\"\n");
        }
    }
}
