
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== CONTACT MANAGEMENT APP =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addContact();
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    searchContact();
                    break;

                case 4:
                    updateContact();
                    break;

                case 5:
                    deleteContact();
                    break;

                case 6:
                    System.out.println("Thank you for using Contact Management App!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    // Add Contact
    static void addContact() {

        System.out.print("Enter Contact ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findContact(id) != null) {
            System.out.println("Contact ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        Contact contact = new Contact(id, name, phone, email);

        contacts.add(contact);

        System.out.println("Contact added successfully!");
    }

    // View Contacts
    static void viewContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available!");
            return;
        }

        System.out.println("\n===== CONTACT LIST =====");

        for (Contact contact : contacts) {
            contact.displayContact();
        }
    }

    // Search Contact
    static void searchContact() {

        System.out.print("Enter Contact ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        Contact contact = findContact(id);

        if (contact != null) {
            System.out.println("Contact Found!");
            contact.displayContact();
        } else {
            System.out.println("Contact not found!");
        }
    }

    // Update Contact
    static void updateContact() {

        System.out.print("Enter Contact ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Contact contact = findContact(id);

        if (contact == null) {
            System.out.println("Contact not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        contact.setName(name);
        contact.setPhone(phone);
        contact.setEmail(email);

        System.out.println("Contact updated successfully!");
    }

    // Delete Contact
    static void deleteContact() {

        System.out.print("Enter Contact ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        Contact contact = findContact(id);

        if (contact != null) {
            contacts.remove(contact);
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    // Find Contact by ID
    static Contact findContact(int id) {

        for (Contact contact : contacts) {
            if (contact.getId() == id) {
                return contact;
            }
        }

        return null;
    }
}
