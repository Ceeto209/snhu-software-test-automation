/** Represents a task with validated fields and an immutable identifier. */
public class Task {
    private final String taskId;
    private String name;
    private String description;

    public Task(String taskId, String name, String description) {
        validateText(taskId, 10, "Task ID");
        validateText(name, 20, "Name");
        validateText(description, 50, "Description");
        this.taskId = taskId;
        this.name = name;
        this.description = description;
    }

    private static void validateText(String value, int maxLength, String fieldName) {
        if (value == null || value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must not be null or longer than " + maxLength + " characters");
        }
    }

    public String getTaskId() { return taskId; }
    public String getName() { return name; }
    public String getDescription() { return description; }

    public void setName(String name) {
        validateText(name, 20, "Name");
        this.name = name;
    }

    public void setDescription(String description) {
        validateText(description, 50, "Description");
        this.description = description;
    }
}
