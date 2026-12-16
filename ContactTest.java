package contactservice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactTest {

    // Test creating a valid contact
    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "12345",
            "John",
            "Smith",
            "1234567890",
            "123 Main Street"
        );

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // Test contact ID cannot be null
    @Test
    public void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                null,
                "John",
                "Smith",
                "1234567890",
                "123 Main Street"
            );
        });
    }

    // Test contact ID cannot exceed 10 characters
    @Test
    public void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345678901",
                "John",
                "Smith",
                "1234567890",
                "123 Main Street"
            );
        });
    }

    // Test first name cannot be null
    @Test
    public void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                null,
                "Smith",
                "1234567890",
                "123 Main Street"
            );
        });
    }

    // Test first name cannot exceed 10 characters
    @Test
    public void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                "Christopher",
                "Smith",
                "1234567890",
                "123 Main Street"
            );
        });
    }

    // Test last name cannot be null
    @Test
    public void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                "John",
                null,
                "1234567890",
                "123 Main Street"
            );
        });
    }

    // Test last name cannot exceed 10 characters
    @Test
    public void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                "John",
                "Washingtonx",
                "1234567890",
                "123 Main Street"
            );
        });
    }

    // Test phone cannot be null
    @Test
    public void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                "John",
                "Smith",
                null,
                "123 Main Street"
            );
        });
    }

    // Test phone must contain exactly 10 digits
    @Test
    public void testPhoneInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                "John",
                "Smith",
                "12345",
                "123 Main Street"
            );
        });
    }

    // Test phone cannot contain letters
    @Test
    public void testPhoneContainsLetters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                "John",
                "Smith",
                "123ABC7890",
                "123 Main Street"
            );
        });
    }

    // Test address cannot be null
    @Test
    public void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                "John",
                "Smith",
                "1234567890",
                null
            );
        });
    }

    // Test address cannot exceed 30 characters
    @Test
    public void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                "12345",
                "John",
                "Smith",
                "1234567890",
                "1234567890123456789012345678901"
            );
        });
    }

    // Test updating contact fields
    @Test
    public void testUpdateContactFields() {
        Contact contact = new Contact(
            "12345",
            "John",
            "Smith",
            "1234567890",
            "123 Main Street"
        );

        contact.setFirstName("James");
        contact.setLastName("Brown");
        contact.setPhone("0987654321");
        contact.setAddress("456 Oak Street");

        assertEquals("James", contact.getFirstName());
        assertEquals("Brown", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());
    }
}