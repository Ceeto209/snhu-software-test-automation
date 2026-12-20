import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    private TaskService service;
    private Task task;

    @BeforeEach
    void setUp() {
        service = new TaskService();
        task = new Task("T001", "Review code", "Review changes");
    }

    @Test
    void addsAndRetrievesTask() {
        service.addTask(task);
        assertSame(task, service.getTask("T001"));
    }

    @Test
    void addsDifferentTasks() {
        service.addTask(task);
        service.addTask(new Task("T002", "Write tests", "Add unit tests"));
        assertNotNull(service.getTask("T001"));
        assertNotNull(service.getTask("T002"));
    }

    @Test
    void rejectsDuplicateIdsAndNullTasks() {
        service.addTask(task);
        assertThrows(IllegalArgumentException.class,
            () -> service.addTask(new Task("T001", "Write tests", "Add unit tests")));
        assertThrows(IllegalArgumentException.class, () -> service.addTask(null));
        assertSame(task, service.getTask("T001"));
    }

    @Test
    void deletesTaskById() {
        service.addTask(task);
        service.deleteTask("T001");
        assertNull(service.getTask("T001"));
    }

    @Test
    void rejectsDeletionOfMissingTask() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask("missing"));
    }

    @Test
    void allowsAddingIdAfterDeletion() {
        service.addTask(task);
        service.deleteTask("T001");
        Task replacement = new Task("T001", "Replacement", "New task");
        service.addTask(replacement);
        assertSame(replacement, service.getTask("T001"));
    }

    @Test
    void updatesAllowedFieldsWithoutChangingId() {
        service.addTask(task);
        service.updateName("T001", "Write tests");
        service.updateDescription("T001", "Add unit tests");
        assertAll(
            () -> assertEquals("T001", task.getTaskId()),
            () -> assertEquals("Write tests", task.getName()),
            () -> assertEquals("Add unit tests", task.getDescription())
        );
    }

    @Test
    void rejectsUpdatesToMissingTasks() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateName("missing", "Write tests")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateDescription("missing", "Add unit tests"))
        );
    }

    @Test
    void invalidUpdatesDoNotModifyTask() {
        service.addTask(task);
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateName("T001", null)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateName("T001", "x".repeat(21))),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateDescription("T001", null)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateDescription("T001", "y".repeat(51)))
        );
        assertEquals("Review code", task.getName());
        assertEquals("Review changes", task.getDescription());
    }

    @Test
    void updatingOneTaskDoesNotChangeAnother() {
        Task other = new Task("T002", "Second", "Other description");
        service.addTask(task);
        service.addTask(other);
        service.updateName("T001", "Updated");
        assertEquals("Second", other.getName());
        assertEquals("Updated", task.getName());
    }
}
