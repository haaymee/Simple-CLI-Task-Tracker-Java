import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.HashMap;

public class TaskManager {

    private static int lastIdUsed = 0;

    private final HashMap<Integer, Task> savedTasks;
    private final String saveFilePath;
    private ObjectMapper mapper;


    public TaskManager()
    {
        this.savedTasks = new HashMap<>();
        this.saveFilePath = "savedTasks.json";
        this.mapper = JsonMapper.builder()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .build();

        LoadSavedTasksFromJson();
    }

    public TaskManager(String saveFilePath)
    {
        savedTasks = new HashMap<>();
        this.saveFilePath = saveFilePath;
        this.mapper = JsonMapper.builder()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .build();

        LoadSavedTasksFromJson();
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
        ObjectNode root = mapper.createObjectNode();
        root.put("lastIdUsed", lastIdUsed);

        ArrayNode taskNodes = mapper.createArrayNode();

        for (Task task : savedTasks.values())
        {
            JsonNode taskNode = mapper.valueToTree(task);
            taskNodes.add(taskNode);
        }

        root.set("tasks", taskNodes);
        mapper.writeValue(new File(saveFilePath), root);
    }

    public void LoadSavedTasksFromJson()
    {
        try {
            JsonNode root = mapper.readTree(new File(saveFilePath));

            lastIdUsed = root.get("lastIdUsed").asInt();

            ArrayNode taskNodes = (ArrayNode) root.get("tasks");
            for (JsonNode taskNode : taskNodes) {
                Task task = mapper.treeToValue(taskNode, Task.class);
                this.savedTasks.putIfAbsent(task.getId(), task);
            }
        }
        catch (JacksonException e) {
            System.out.println("Mapping of JSON string to Task model failed.");
        }
    }

    public void ShowAllSavedTasks()
    {
        for (Task task : this.savedTasks.values())
            System.out.println(task);
    }
}
