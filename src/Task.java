import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@JsonPropertyOrder({"id","title","status","createdAt","updatedAt"})
public class Task {

    private int id;
    private String title;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task()
    {

    }

    public Task(String title)
    {
        this.id = 0;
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
                " status from " + "\"" + this.status.getStatusString() + "\"" +
                " to " + "\"" + newStatus.getStatusString() + "\"";

        System.out.println(message);

        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
    }


    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MMM dd - h:mm a");

        return "\nTask ID: " + this.id +
                "\nTask Title: " + this.title +
                "\nTask Status: " + this.status.getStatusString() +
                "\nCreated At: " + this.createdAt.format(formatter) +
                "\nUpdated At: " + this.updatedAt.format(formatter) + "\n";
    }
}
