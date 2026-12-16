package contactservice;

import java.util.ArrayList;

public class ContactService {

    private final ArrayList<Contact> contacts = new ArrayList<>();

    // Add a new contact
    public void addContact(Contact contact) {

        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (findContact(contact.getContactId()) != null) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        contacts.add(contact);
    }

    // Delete a contact using its ID
    public void deleteContact(String contactId) {

        Contact contact = findContact(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        contacts.remove(contact);
    }

    // Update a contact's first name
    public void updateFirstName(String contactId, String firstName) {

        Contact contact = findContact(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        contact.setFirstName(firstName);
    }

    // Update a contact's last name
    public void updateLastName(String contactId, String lastName) {

        Contact contact = findContact(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        contact.setLastName(lastName);
    }

    // Update a contact's phone number
    public void updatePhone(String contactId, String phone) {

        Contact contact = findContact(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        contact.setPhone(phone);
    }

    // Update a contact's address
    public void updateAddress(String contactId, String address) {

        Contact contact = findContact(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        contact.setAddress(address);
    }

    // Find a contact using its ID
    private Contact findContact(String contactId) {

        for (Contact contact : contacts) {

            if (contact.getContactId().equals(contactId)) {
                return contact;
            }
        }

        return null;
    }
}