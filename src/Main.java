import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CsvStorage storage = new CsvStorage("data.csv");
        TrackerService service = new TrackerService(storage);
        Scanner scanner = new Scanner(System.in);

        // Simple background Runnable thread (like your concurrency slide)
        Runnable reminderTask = () -> {
            try {
                while (true) {
                    Thread.sleep(20000); // Every 20 seconds
                    int pending = service.getPendingTaskCount();
                    if (pending > 0) {
                        System.out.println("\n[Reminder Thread] You still have " + pending + " unfinished task(s).");
                    }
                }
            } catch (InterruptedException e) {
                // Exit cleanly when program ends
            }
        };
        Thread reminderThread = new Thread(reminderTask);
        reminderThread.setDaemon(true);
        reminderThread.start();

        boolean running = true;
        while (running) {
            System.out.println("\n=== Task & Habit Tracker ===");
            System.out.println("1. Add Task");
            System.out.println("2. Add Habit");
            System.out.println("3. View All Items");
            System.out.println("4. Complete Item by ID");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Task title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Due date (e.g. 2026-12-20): ");
                    String dueDate = scanner.nextLine().trim();
                    service.addTask(title, dueDate);
                    System.out.println("Task added.");
                    break;
                case "2":
                    System.out.print("Habit title: ");
                    String habitTitle = scanner.nextLine().trim();
                    service.addHabit(habitTitle);
                    System.out.println("Habit added.");
                    break;
                case "3":
                    service.printAll();
                    break;
                case "4":
                    System.out.print("Enter item ID to complete: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        if (service.completeItem(id)) {
                            System.out.println("Item updated!");
                        } else {
                            System.out.println("ID not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }
                    break;
                case "5":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try 1-5.");
            }
        }
        scanner.close();
    }
}