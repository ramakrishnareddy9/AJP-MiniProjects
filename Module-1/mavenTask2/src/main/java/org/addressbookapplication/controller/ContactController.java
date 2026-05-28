package org.addressbookapplication.controller;


import org.addressbookapplication.model.Contact;
import org.addressbookapplication.model.ContactModel;
import org.addressbookapplication.view.ContactView;

public class ContactController {
    private ContactModel model;
    private ContactView view;

    public ContactController(ContactModel model, ContactView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        while (true) {
            view.showMenu();
            String choice = view.input("");

            switch (choice) {
                case "1" -> addContact();
                case "2" -> view.displayContacts(model.getAllContacts());
                case "3" -> searchContact();
                case "4" -> updateContact();
                case "5" -> deleteContact();
                case "6" -> {
                    view.displayMessage("System shutdown. Execution complete.");
                    return;
                }
                default -> view.displayMessage("Invalid option. Retry.");
            }
        }
    }

    private void addContact() {
        String name = view.input("Enter name: ");
        String phone = view.input("Enter phone: ");
        String email = view.input("Enter email: ");
        model.addContact(new Contact(name, phone, email));
        view.displayMessage("Contact added successfully.");
    }

    private void searchContact() {
        String name = view.input("Enter name to search: ");
        Contact c = model.findContact(name);
        view.displayMessage(c != null ? c.toString() : "Contact not found.");
    }

    private void updateContact() {
        String name = view.input("Enter name to update: ");
        Contact c = model.findContact(name);
        if (c != null) {
            c.setPhone(view.input("Enter new phone: "));
            c.setEmail(view.input("Enter new email: "));
            view.displayMessage("Contact updated.");
        } else {
            view.displayMessage("Contact not found.");
        }
    }

    private void deleteContact() {
        String name = view.input("Enter name to delete: ");
        boolean removed = model.deleteContact(name);
        view.displayMessage(removed ? "Contact deleted." : "Contact not found.");
    }
}
