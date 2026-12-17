import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvStorage {
    private final String filePath;

    public CsvStorage(String filePath) {
        this.filePath = filePath;
    }

    // Synchronized so threads don't write/read the file at the exact same time
    public synchronized void save(List<Item> items) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            for (Item item : items) {
                writer.println(item.toCsv());
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public synchronized List<Item> load() {
        List<Item> items = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return items;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 5) continue;

                String type = parts[0];
                int id = Integer.parseInt(parts[1]);
                String title = parts[2];
                boolean completed = Boolean.parseBoolean(parts[3]);

                if (type.equals("TASK")) {
                    items.add(new Task(id, title, completed, parts[4]));
                } else if (type.equals("HABIT")) {
                    int streak = Integer.parseInt(parts[4]);
                    items.add(new Habit(id, title, completed, streak));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return items;
    }
}