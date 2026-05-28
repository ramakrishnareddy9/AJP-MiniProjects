package org.addressbookapplication.model;

import java.util.*;

public class ContactModel {
    private List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public boolean deleteContact(String name) {
        return contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
    }

    public Contact findContact(String name) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public List<Contact> getAllContacts() {
        return contacts;
    }
}