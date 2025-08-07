package addressbook;

import java.util.*;

public class ContactController {
    private List<Contact> contacts = new ArrayList<>();
    private ContactView view = new ContactView();

    public void start() {
        while (true) {
            view.showMessage("\n1. Add  2. Edit  3. Delete  4. Search  5. Sort  6. Display All  7. Exit");
            String choice = view.getInput("Enter your choice: ");
            switch (choice) {
                case "1" -> addContact(view.getContactDetails());
                case "2" -> {
                    String name = view.getInput("Enter name to edit: ");
                    editContact(name, view.getContactDetails());
                }
                case "3" -> {
                    String name = view.getInput("Enter name to delete: ");
                    deleteContact(name);
                }
                case "4" -> {
                    String field = view.getInput("Search by (name/phone/email): ");
                    String keyword = view.getInput("Enter keyword: ");
                    searchBy(field, keyword);
                }
                case "5" -> {
                    String criteria = view.getInput("Sort by (name/phone/email): ");
                    sortContacts(criteria);
                }
                case "6" -> displayAllContacts();
                case "7" -> {
                    view.showMessage("Exiting...");
                    return;
                }
                default -> view.showMessage("Invalid choice. Try again.");
            }
        }
    }

    public void addContact(Contact contact) {
        contacts.add(contact);
        view.showMessage("Contact added successfully.");
    }

    public void editContact(String name, Contact updatedContact) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().equalsIgnoreCase(name)) {
                contacts.set(i, updatedContact);
                view.showMessage("Contact updated successfully.");
                return;
            }
        }
        view.showMessage("Contact not found.");
    }

    public void deleteContact(String name) {
        boolean removed = contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
        view.showMessage(removed ? "Contact deleted." : "Contact not found.");
    }

    public void searchBy(String field, String keyword) {
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            switch (field.toLowerCase()) {
                case "name" -> {
                    if (c.getName().equalsIgnoreCase(keyword)) result.add(c);
                }
                case "phone" -> {
                    if (c.getPhone().equalsIgnoreCase(keyword)) result.add(c);
                }
                case "email" -> {
                    if (c.getEmail().equalsIgnoreCase(keyword)) result.add(c);
                }
            }
        }
        if (result.isEmpty()) view.showMessage("No contacts found.");
        else view.displayAllContacts(result);
    }

    public void sortContacts(String criteria) {
        switch (criteria.toLowerCase()) {
            case "name" -> contacts.sort(Comparator.comparing(Contact::getName));
            case "phone" -> contacts.sort(Comparator.comparing(Contact::getPhone));
            case "email" -> contacts.sort(Comparator.comparing(Contact::getEmail));
            default -> {
                view.showMessage("Invalid sorting criteria.");
                return;
            }
        }
        view.showMessage("Contacts sorted by " + criteria + ":");
        view.displayAllContacts(contacts);
    }

    public void displayAllContacts() {
        view.displayAllContacts(contacts);
    }
}
