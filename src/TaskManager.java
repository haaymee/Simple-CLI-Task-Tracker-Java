import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;

public class TaskManager {

    private static int lastIdUsed = 0;

    private HashMap<Integer, Task> savedTasks;
    private String saveFilePath;

    public TaskManager()
    {
        savedTasks = new HashMap<>();
        this.saveFilePath = "savedTasks.json";
    }

    public TaskManager(String saveFilePath)
    {
        savedTasks = new HashMap<>();
        this.saveFilePath = saveFilePath;
    }

    public void AddTask(String title)
    {
        Task task = new Task(title);
        task.setId(lastIdUsed++);

        if (savedTasks.putIfAbsent(task.getId(), task) != null)
        {
            System.out.println("Task adding failed. Task Id already exists in collection");
            return;
        }

        System.out.format("Task added successfully (ID: %d)\n", task.getId());
    }

    public Task GetTaskById(int id)
    {
        return savedTasks.get(id);
    }

    public void SerializeTasks()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("\t\"lastIdUsed\": ").append(lastIdUsed).append(",\n");

        for (int key : savedTasks.keySet())
        {
            sb.append(String.format("\t\"%d\": ", key)).append(MapTaskToJson(savedTasks.get(key)))
                .append(",\n");
        }
        sb.delete(sb.length()-2, sb.length()-1);
        sb.append("}\n");

        Path filePath = Paths.get(this.saveFilePath);
        try {
            Files.writeString(filePath, sb.toString(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Could not save tasks to specified file path.");
        }
    }

    public String MapTaskToJson(Task task)
    {
        return "{\n" +
                "\t\t\"id\": " + task.getId() + ",\n" +
                "\t\t\"title\": " + String.format("\"%s\"", task.getTitle()) + ",\n" +
                "\t\t\"status\": " + String.format("\"%s\"", task.getStatus()) + ",\n" +
                "\t\t\"createdAt\": " + String.format("\"%s\"", task.getCreatedAt()) + ",\n" +
                "\t\t\"updatedAt\": " + String.format("\"%s\"", task.getUpdatedAt()) + "\n" +
                "\t}";
    }
}
