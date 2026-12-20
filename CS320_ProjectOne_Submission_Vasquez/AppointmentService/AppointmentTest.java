import java.util.Date;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {
    private Date futureDate() {
        return new Date(System.currentTimeMillis() + 86_400_000L);
    }

    @Test
    void createsValidAppointment() {
        Date date = futureDate();
        Appointment appointment = new Appointment("A001", date, "Review project");
        assertAll(
            () -> assertEquals("A001", appointment.getAppointmentId()),
            () -> assertEquals(date, appointment.getAppointmentDate()),
            () -> assertEquals("Review project", appointment.getDescription())
        );
    }

    @Test
    void acceptsMaximumIdLength() {
        String id = "1234567890";
        assertEquals(id, new Appointment(id, futureDate(), "Review").getAppointmentId());
    }

    @Test
    void rejectsNullId() {
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment(null, futureDate(), "Review"));
    }

    @Test
    void rejectsIdLongerThanTenCharacters() {
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("x".repeat(11), futureDate(), "Review"));
    }

    @Test
    void appointmentIdIsImmutable() throws NoSuchFieldException {
        assertTrue(Modifier.isFinal(Appointment.class.getDeclaredField("appointmentId").getModifiers()));
        assertThrows(NoSuchMethodException.class,
            () -> Appointment.class.getMethod("setAppointmentId", String.class));
    }

    @Test
    void rejectsNullDate() {
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("A001", null, "Review"));
    }

    @Test
    void rejectsPastDate() {
        Date past = new Date(System.currentTimeMillis() - 86_400_000L);
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("A001", past, "Review"));
    }

    @Test
    void acceptsMaximumDescriptionLength() {
        String description = "x".repeat(50);
        assertEquals(description,
            new Appointment("A001", futureDate(), description).getDescription());
    }

    @Test
    void rejectsNullDescription() {
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("A001", futureDate(), null));
    }

    @Test
    void rejectsDescriptionLongerThanFiftyCharacters() {
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("A001", futureDate(), "x".repeat(51)));
    }

    @Test
    void changingOriginalDateDoesNotModifyAppointment() {
        Date date = futureDate();
        long originalTime = date.getTime();
        Appointment appointment = new Appointment("A001", date, "Review");
        date.setTime(0);
        assertEquals(originalTime, appointment.getAppointmentDate().getTime());
    }

    @Test
    void changingReturnedDateDoesNotModifyAppointment() {
        Date date = futureDate();
        Appointment appointment = new Appointment("A001", date, "Review");
        appointment.getAppointmentDate().setTime(0);
        assertEquals(date, appointment.getAppointmentDate());
    }
}
