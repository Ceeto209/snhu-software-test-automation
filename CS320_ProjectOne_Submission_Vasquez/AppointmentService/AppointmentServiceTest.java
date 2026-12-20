import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppointmentServiceTest {
    private AppointmentService service;
    private Appointment appointment;

    private Appointment createAppointment(String id) {
        return new Appointment(id, new Date(System.currentTimeMillis() + 86_400_000L), "Review project");
    }

    @BeforeEach
    void setUp() {
        service = new AppointmentService();
        appointment = createAppointment("A001");
    }

    @Test
    void addsAndRetrievesAppointment() {
        service.addAppointment(appointment);
        assertSame(appointment, service.getAppointment("A001"));
    }

    @Test
    void addsAppointmentsWithDifferentIds() {
        Appointment other = createAppointment("A002");
        service.addAppointment(appointment);
        service.addAppointment(other);
        assertSame(appointment, service.getAppointment("A001"));
        assertSame(other, service.getAppointment("A002"));
    }

    @Test
    void rejectsDuplicateIdsWithoutReplacingOriginal() {
        service.addAppointment(appointment);
        assertThrows(IllegalArgumentException.class,
            () -> service.addAppointment(createAppointment("A001")));
        assertSame(appointment, service.getAppointment("A001"));
    }

    @Test
    void rejectsNullAppointment() {
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(null));
    }

    @Test
    void deletesAppointmentById() {
        service.addAppointment(appointment);
        service.deleteAppointment("A001");
        assertNull(service.getAppointment("A001"));
    }

    @Test
    void rejectsDeletionOfMissingAppointment() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment("missing"));
    }

    @Test
    void allowsAddingIdAfterDeletion() {
        service.addAppointment(appointment);
        service.deleteAppointment("A001");
        Appointment replacement = createAppointment("A001");
        service.addAppointment(replacement);
        assertSame(replacement, service.getAppointment("A001"));
    }

    @Test
    void deletingOneAppointmentDoesNotAffectAnother() {
        Appointment other = createAppointment("A002");
        service.addAppointment(appointment);
        service.addAppointment(other);
        service.deleteAppointment("A001");
        assertNull(service.getAppointment("A001"));
        assertSame(other, service.getAppointment("A002"));
    }
}
