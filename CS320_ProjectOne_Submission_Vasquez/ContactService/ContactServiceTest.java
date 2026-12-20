import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact("C001", "Alex", "Smith", "1234567890", "123 Main St");
    }

    @Test
    void addsAndRetrievesContact() {
        service.addContact(contact);
        assertSame(contact, service.getContact("C001"));
    }

    @Test
    void addsDifferentContacts() {
        service.addContact(contact);
        service.addContact(new Contact("C002", "Jamie", "Jones", "0987654321", "456 Elm St"));
        assertNotNull(service.getContact("C001"));
        assertNotNull(service.getContact("C002"));
    }

    @Test
    void rejectsDuplicateIdsAndNullContacts() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.addContact(
            new Contact("C001", "Jamie", "Jones", "0987654321", "456 Elm St")));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
        assertSame(contact, service.getContact("C001"));
    }

    @Test
    void deletesContactById() {
        service.addContact(contact);
        service.deleteContact("C001");
        assertNull(service.getContact("C001"));
    }

    @Test
    void rejectsDeletionOfMissingContact() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("missing"));
    }

    @Test
    void updatesAllAllowedFieldsWithoutChangingId() {
        service.addContact(contact);
        service.updateFirstName("C001", "Jamie");
        service.updateLastName("C001", "Jones");
        service.updatePhone("C001", "0987654321");
        service.updateAddress("C001", "456 Elm St");
        assertAll(
            () -> assertEquals("C001", contact.getContactId()),
            () -> assertEquals("Jamie", contact.getFirstName()),
            () -> assertEquals("Jones", contact.getLastName()),
            () -> assertEquals("0987654321", contact.getPhone()),
            () -> assertEquals("456 Elm St", contact.getAddress())
        );
    }

    @Test
    void rejectsUpdatesToMissingContacts() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("missing", "Jamie")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateLastName("missing", "Jones")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updatePhone("missing", "0987654321")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateAddress("missing", "456 Elm St"))
        );
    }

    @Test
    void invalidUpdatesDoNotModifyContact() {
        service.addContact(contact);
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C001", null)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateLastName("C001", "12345678901")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updatePhone("C001", "123")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.updateAddress("C001", "1234567890123456789012345678901"))
        );
        assertEquals("Alex", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }
}
