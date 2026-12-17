public abstract class Item {
    private int id;
    private String title;
    private boolean completed;

    public Item(int id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    protected void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public abstract void markDone();
    public abstract String getSummary();
    public abstract String toCsv();
}