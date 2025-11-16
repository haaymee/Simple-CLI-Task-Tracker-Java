import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;

public class TaskManager {

    private static int lastIdUsed = 0;

    private final HashMap<Integer, Task> savedTasks;
    private final String saveFilePath;

    public TaskManager()
    {
        this.savedTasks = new HashMap<>();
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
        ObjectMapper objectMapper = new ObjectMapper();
        System.out.println(objectMapper);
    }

    public void LoadSavedTasksFromJson()
    {
        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(saveFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        content.toString().trim();
    }

    private String MapTaskToJson(Task task)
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
