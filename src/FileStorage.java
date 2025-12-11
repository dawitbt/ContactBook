import java.io.*;
import java.util.*;

public class FileStorage {
    private static final String FILE = "contacts.txt";

    private static String esc(String s) {
        return s.replace("|", "/");
    }

    public static void save(List<Contact> contacts) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Contact c : contacts) {
                pw.println(
                    esc(c.getName()) + "|" +
                    esc(c.getPhone()) + "|" +
                    esc(c.getEmail()) + "|" +
                    esc(c.getAddress())
                );
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public static List<Contact> load() {
        List<Contact> list = new ArrayList<>();
        File file = new File(FILE);

        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 4) {
                    try {
                        list.add(new Contact(p[0], p[1], p[2], p[3]));
                    } catch (Exception ignored) {}
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading: " + e.getMessage());
        }

        return list;
    }
}
