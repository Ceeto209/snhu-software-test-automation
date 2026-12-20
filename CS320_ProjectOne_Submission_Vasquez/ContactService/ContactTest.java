import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContactTest {
    @Test
    void validContactStoresAllFields() {
        Contact contact = new Contact("C001", "Alex", "Smith", "1234567890", "123 Main St");
        assertAll(
            () -> assertEquals("C001", contact.getContactId()),
            () -> assertEquals("Alex", contact.getFirstName()),
            () -> assertEquals("Smith", contact.getLastName()),
            () -> assertEquals("1234567890", contact.getPhone()),
            () -> assertEquals("123 Main St", contact.getAddress())
        );
    }

    @Test
    void acceptsMaximumLengthsAndDigitPhone() {
        Contact contact = new Contact("1234567890", "1234567890", "abcdefghij",
                                      "0000000000", "123456789012345678901234567890");
        assertEquals(10, contact.getContactId().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(30, contact.getAddress().length());
        assertEquals("0000000000", contact.getPhone());
    }

    @Test
    void rejectsInvalidIds() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact(null, "Alex", "Smith", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("12345678901", "Alex", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void rejectsInvalidFirstNames() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", null, "Smith", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "12345678901", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void rejectsInvalidLastNames() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", null, "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", "12345678901", "1234567890", "123 Main St"));
    }

    @Test
    void rejectsInvalidPhoneNumbers() {
        for (String phone : new String[] {null, "123456789", "12345678901", "12345abc90", "123-456-7890"}) {
            assertThrows(IllegalArgumentException.class,
                () -> new Contact("C001", "Alex", "Smith", phone, "123 Main St"));
        }
    }

    @Test
    void rejectsInvalidAddresses() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", "Smith", "1234567890", null));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", "Smith", "1234567890", "1234567890123456789012345678901"));
    }

    @Test
    void settersUpdateFieldsAndPreserveId() {
        Contact contact = new Contact("C001", "Alex", "Smith", "1234567890", "123 Main St");
        contact.setFirstName("Jamie");
        contact.setLastName("Jones");
        contact.setPhone("0987654321");
        contact.setAddress("456 Elm St");
        assertAll(
            () -> assertEquals("C001", contact.getContactId()),
            () -> assertEquals("Jamie", contact.getFirstName()),
            () -> assertEquals("Jones", contact.getLastName()),
            () -> assertEquals("0987654321", contact.getPhone()),
            () -> assertEquals("456 Elm St", contact.getAddress())
        );
    }

    @Test
    void settersRejectInvalidValuesWithoutChangingExistingValues() {
        Contact contact = new Contact("C001", "Alex", "Smith", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("invalid"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertEquals("Alex", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }
    @Test
    void contactIdIsImmutable() throws NoSuchFieldException {
        assertTrue(java.lang.reflect.Modifier.isFinal(
            Contact.class.getDeclaredField("contactId").getModifiers()));
        assertThrows(NoSuchMethodException.class,
            () -> Contact.class.getMethod("setContactId", String.class));
    }
}
