package contactservice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    // Test 1: Add contacts and reject duplicate IDs
    @Test
    public void testAddAndUniqueContact() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
            "12345",
            "John",
            "Smith",
            "1234567890",
            "123 Main Street"
        );

        // Add the contact
        service.addContact(contact);

        // A duplicate ID should be rejected
        Contact duplicateContact = new Contact(
            "12345",
            "James",
            "Brown",
            "0987654321",
            "456 Oak Street"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(duplicateContact);
        });
    }

    // Test 2: Delete a contact using its ID
    @Test
    public void testDeleteContact() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
            "12345",
            "John",
            "Smith",
            "1234567890",
            "123 Main Street"
        );

        service.addContact(contact);

        // Delete the contact
        service.deleteContact("12345");

        // Updating the deleted contact should fail
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("12345", "James");
        });
    }

    // Test 3: Update all permitted contact fields
    @Test
    public void testUpdateContactFields() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
            "12345",
            "John",
            "Smith",
            "1234567890",
            "123 Main Street"
        );

        service.addContact(contact);

        // Update the contact fields
        service.updateFirstName("12345", "James");
        service.updateLastName("12345", "Brown");
        service.updatePhone("12345", "0987654321");
        service.updateAddress("12345", "456 Oak Street");

        // Verify the updated information
        assertEquals("James", contact.getFirstName());
        assertEquals("Brown", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());
    }
}
