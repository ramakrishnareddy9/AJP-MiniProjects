package org.addressbookapplication.view;


import org.addressbookapplication.model.Contact;

import java.util.List;
import java.util.Scanner;

public class ContactView {
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Contact");
        System.out.println("2. View All Contacts");
        System.out.println("3. Search Contact");
        System.out.println("4. Update Contact");
        System.out.println("5. Delete Contact");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    public String input(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayContacts(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }
        contacts.forEach(System.out::println);
    }
}
