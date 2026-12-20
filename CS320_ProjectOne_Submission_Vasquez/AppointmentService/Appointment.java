import java.util.Date;

/** Represents an appointment with validated fields and an immutable ID. */
public class Appointment {
    private final String appointmentId;
    private final Date appointmentDate;
    private final String description;

    public Appointment(String appointmentId, Date appointmentDate, String description) {
        validateText(appointmentId, 10, "Appointment ID");
        if (appointmentDate == null) {
            throw new IllegalArgumentException("Appointment date must not be null");
        }
        Date dateCopy = new Date(appointmentDate.getTime());
        if (dateCopy.before(new Date())) {
            throw new IllegalArgumentException("Appointment date must not be in the past");
        }
        validateText(description, 50, "Description");
        this.appointmentId = appointmentId;
        this.appointmentDate = dateCopy;
        this.description = description;
    }

    private static void validateText(String value, int maxLength, String fieldName) {
        if (value == null || value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must not be null or longer than " + maxLength + " characters");
        }
    }

    public String getAppointmentId() { return appointmentId; }
    public Date getAppointmentDate() { return new Date(appointmentDate.getTime()); }
    public String getDescription() { return description; }
}
