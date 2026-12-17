public class Habit extends Item {
    private int streak;

    public Habit(int id, String title, boolean completed, int streak) {
        super(id, title, completed);
        this.streak = streak;
    }

    public int getStreak() {
        return streak;
    }

    @Override
    public void markDone() {
        streak++;
        setCompleted(true);
    }

    @Override
    public String getSummary() {
        return "[Habit #" + getId() + "] " + getTitle() + " (Streak: " + streak + ")";
    }

    @Override
    public String toCsv() {
        return "HABIT," + getId() + "," + getTitle() + "," + isCompleted() + "," + streak;
    }
}