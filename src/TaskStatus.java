public enum TaskStatus {

    TODO("To Do"),
    IN_PROGRESS("In Progress"),
    DONE("Done");

    private final String status;

    TaskStatus(String status)
    {
        this.status = status;
    }

    public String getStatusString() {
        return status;
    }
}
