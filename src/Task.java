public class Task extends Item {
    private String dueDate;

    public Task(int id, String title, boolean completed, String dueDate) {
        super(id, title, completed);
        this.dueDate = dueDate;
    }

    @Override
    public void markDone() {
        setCompleted(true);
    }

    @Override
    public String getSummary() {
        String status = isCompleted() ? "[DONE]" : "[TODO]";
        return "[Task #" + getId() + "] " + status + " " + getTitle() + " (Due: " + dueDate + ")";
    }

    @Override
    public String toCsv() {
        return "TASK," + getId() + "," + getTitle() + "," + isCompleted() + "," + dueDate;
    }
}