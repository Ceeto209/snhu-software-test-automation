import java.util.HashMap;
import java.util.Map;

/** Stores and manages tasks in memory, keyed by their immutable IDs. */
public class TaskService {
    private final Map<String, Task> tasks = new HashMap<>();

    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID already exists");
        }
        tasks.put(task.getTaskId(), task);
    }

    public void deleteTask(String taskId) {
        if (tasks.remove(taskId) == null) {
            throw new IllegalArgumentException("Task ID not found");
        }
    }

    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }

    private Task requireTask(String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found");
        }
        return task;
    }

    public void updateName(String taskId, String name) {
        requireTask(taskId).setName(name);
    }

    public void updateDescription(String taskId, String description) {
        requireTask(taskId).setDescription(description);
    }
}
