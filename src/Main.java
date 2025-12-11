import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ContactManager manager = new ContactManager();

    public static void main(String[] args) {
        banner();
        manager.setContacts(FileStorage.load());
        System.out.println("Loaded " + manager.listContacts().size() + " contacts.\n");

        int choice = 0;
        while (choice != 6) {
            showMenu();
            choice = getInt("Choose: ");

            switch (choice) {
                case 1 -> addContactUI();
                case 2 -> deleteContactUI();
                case 3 -> searchContactUI();
                case 4 -> updateContactUI();
                case 5 -> listContactsUI();
                case 6 -> saveAndExit();
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void banner() {
        System.out.println("=======================================");
        System.out.println("        CONTACT BOOK APPLICATION        ");
        System.out.println("=======================================\n");
    }

    private static void showMenu() {
        System.out.println("1. Add Contact");
        System.out.println("2. Delete Contact");
        System.out.println("3. Search Contact");
        System.out.println("4. Update Contact");
        System.out.println("5. List All Contacts");
        System.out.println("6. Save & Exit");
    }

    private static int getInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Enter a valid number!");
            }
        }
    }

    private static void addContactUI() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Phone: ");
            String phone = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            System.out.print("Address: ");
            String address = scanner.nextLine();

            Contact c = new Contact(name, phone, email, address);

            if (manager.addContact(c))
                System.out.println("Contact added!");
            else
                System.out.println("A contact with this name already exists!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteContactUI() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        if (manager.deleteContact(name))
            System.out.println("Deleted successfully!");
        else
            System.out.println("Contact not found!");
    }

    // private static void searchContactUI() {
    //     System.out.print("Keyword: ");
    //     String k = scanner.nextLine();

    //     List<Contact> results = manager.searchContact(k);

    //     if (results.isEmpty())
    //         System.out.println("No matches.");
    //     else
    //         results.forEach(System.out::println);
    // }
private static void searchContactUI() {
    System.out.print("Keyword: ");
    String k = scanner.nextLine();

    List<Contact> results = manager.searchContact(k);

    if (results.isEmpty())
        System.out.println("No matches.");
    else
        results.forEach(c -> System.out.println(c));
}


    private static void updateContactUI() {
        System.out.print("Enter name to update: ");
        String name = scanner.nextLine();

        try {
            System.out.print("New Phone: ");
            String phone = scanner.nextLine();

            System.out.print("New Email: ");
            String email = scanner.nextLine();

            System.out.print("New Address: ");
            String addr = scanner.nextLine();

            Contact updated = new Contact(name, phone, email, addr);

            if (manager.updateContact(name, updated))
                System.out.println("Updated!");
            else
                System.out.println("Contact not found!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // private static void listContactsUI() {
    //     List<Contact> list = manager.listContacts();
    //     if (list.isEmpty()) System.out.println("No contacts.");
    //     else list.forEach(System.out::println);
    // }
    private static void listContactsUI() {
    List<Contact> list = manager.listContacts();
    if (list.isEmpty()) System.out.println("No contacts.");
    else
        list.forEach(c -> System.out.println(c));
}

    private static void saveAndExit() {
        FileStorage.save(manager.getContacts());
        System.out.println("Saved. Goodbye!");
        System.exit(0);
    }
}
