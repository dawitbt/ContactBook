import java.util.*;

public class ContactManager {
    private List<Contact> contacts = new ArrayList<>();

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    public boolean addContact(Contact c) {
        for (Contact existing : contacts) {
            if (existing.getName().equalsIgnoreCase(c.getName()))
                return false;
        }
        contacts.add(c);
        return true;
    }

    public boolean deleteContact(String name) {
        return contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
    }

    public List<Contact> searchContact(String keyword) {
        List<Contact> results = new ArrayList<>();
        String k = keyword.toLowerCase();

        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(k) ||
                c.getPhone().contains(keyword) ||
                c.getEmail().toLowerCase().contains(k) ||
                c.getAddress().toLowerCase().contains(k)) {
                results.add(c);
            }
        }
        return results;
    }

    public List<Contact> listContacts() {
        contacts.sort(Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));
        return contacts;
    }

    public boolean updateContact(String name, Contact updated) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().equalsIgnoreCase(name)) {
                contacts.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public List<Contact> getContacts() {
        return contacts;
    }
}
