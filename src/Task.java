import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {

    private int id;
    private String title;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(String title)
    {
        id = 0;
        this.title = title;
        this.status = TaskStatus.TODO;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.of(createdAt.toLocalDate(), createdAt.toLocalTime());
    }

    public void EditTitle(String newTitle)
    {
        String message = "Changed Task " + this.id +
                " title from " + "\"" + this.title + "\"" +
                " to " + "\"" + newTitle + "\"";

        System.out.println(message);

        this.title = newTitle;
        this.updatedAt = LocalDateTime.now();
    }

    public void EditStatus(TaskStatus newStatus)
    {
        String message = "Changed Task " + this.id +
                " status from " + "\"" + this.status.getStatus() + "\"" +
                " to " + "\"" + newStatus.getStatus() + "\"";

        System.out.println(message);

        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        return "\nTask ID: " + this.id +
                "\nTask Title: " + this.title +
                "\nTask Status: " + this.status.getStatus() +
                "\nCreated At: " + this.createdAt.format(formatter) +
                "\nUpdated At: " + this.updatedAt.format(formatter) + "\n";
    }
}
