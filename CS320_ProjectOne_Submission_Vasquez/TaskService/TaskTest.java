import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    @Test
    void validTaskStoresAllFields() {
        Task task = new Task("T001", "Review code", "Review changes before merging");
        assertAll(
            () -> assertEquals("T001", task.getTaskId()),
            () -> assertEquals("Review code", task.getName()),
            () -> assertEquals("Review changes before merging", task.getDescription())
        );
    }

    @Test
    void acceptsMaximumFieldLengths() {
        Task task = new Task("1234567890", "12345678901234567890",
            "12345678901234567890123456789012345678901234567890");
        assertEquals(10, task.getTaskId().length());
        assertEquals(20, task.getName().length());
        assertEquals(50, task.getDescription().length());
    }

    @Test
    void rejectsInvalidIds() {
        assertThrows(IllegalArgumentException.class,
            () -> new Task(null, "Review code", "Review changes"));
        assertThrows(IllegalArgumentException.class,
            () -> new Task("12345678901", "Review code", "Review changes"));
    }

    @Test
    void rejectsInvalidNames() {
        assertThrows(IllegalArgumentException.class,
            () -> new Task("T001", null, "Review changes"));
        assertThrows(IllegalArgumentException.class,
            () -> new Task("T001", "123456789012345678901", "Review changes"));
    }

    @Test
    void rejectsInvalidDescriptions() {
        assertThrows(IllegalArgumentException.class,
            () -> new Task("T001", "Review code", null));
        assertThrows(IllegalArgumentException.class,
            () -> new Task("T001", "Review code", "x".repeat(51)));
    }

    @Test
    void settersUpdateFieldsAndPreserveId() {
        Task task = new Task("T001", "Review code", "Review changes");
        task.setName("Write tests");
        task.setDescription("Add regression tests");
        assertAll(
            () -> assertEquals("T001", task.getTaskId()),
            () -> assertEquals("Write tests", task.getName()),
            () -> assertEquals("Add regression tests", task.getDescription())
        );
    }

    @Test
    void settersAcceptMaximumFieldLengths() {
        Task task = new Task("T001", "Initial", "Initial description");
        task.setName("x".repeat(20));
        task.setDescription("y".repeat(50));
        assertEquals(20, task.getName().length());
        assertEquals(50, task.getDescription().length());
    }

    @Test
    void settersRejectInvalidValuesWithoutChangingFields() {
        Task task = new Task("T001", "Review code", "Review changes");
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> task.setName(null)),
            () -> assertThrows(IllegalArgumentException.class, () -> task.setName("x".repeat(21))),
            () -> assertThrows(IllegalArgumentException.class, () -> task.setDescription(null)),
            () -> assertThrows(IllegalArgumentException.class, () -> task.setDescription("y".repeat(51)))
        );
        assertEquals("Review code", task.getName());
        assertEquals("Review changes", task.getDescription());
    }
    @Test
    void taskIdIsImmutable() throws NoSuchFieldException {
        assertTrue(java.lang.reflect.Modifier.isFinal(
            Task.class.getDeclaredField("taskId").getModifiers()));
        assertThrows(NoSuchMethodException.class,
            () -> Task.class.getMethod("setTaskId", String.class));
    }
}
