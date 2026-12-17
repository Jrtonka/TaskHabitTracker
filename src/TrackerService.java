import java.util.ArrayList;
import java.util.List;

public class TrackerService {
    private final List<Item> items = new ArrayList<>();
    private final CsvStorage storage;
    private int nextId = 1;

    public TrackerService(CsvStorage storage) {
        this.storage = storage;
        items.addAll(storage.load());
        for (Item item : items) {
            if (item.getId() >= nextId) {
                nextId = item.getId() + 1;
            }
        }
    }

    public synchronized void addTask(String title, String dueDate) {
        items.add(new Task(nextId++, title, false, dueDate));
        storage.save(items);
    }

    public synchronized void addHabit(String title) {
        items.add(new Habit(nextId++, title, false, 0));
        storage.save(items);
    }

    public synchronized boolean completeItem(int id) {
        for (Item item : items) {
            if (item.getId() == id) {
                item.markDone();
                storage.save(items);
                return true;
            }
        }
        return false;
    }

    public synchronized void printAll() {
        if (items.isEmpty()) {
            System.out.println("No items yet.");
            return;
        }
        for (Item item : items) {
            System.out.println(item.getSummary());
        }
    }

    public synchronized int getPendingTaskCount() {
        int count = 0;
        for (Item item : items) {
            if (item instanceof Task && !item.isCompleted()) {
                count++;
            }
        }
        return count;
    }
}