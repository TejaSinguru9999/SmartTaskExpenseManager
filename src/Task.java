public class Task {
    private String title;
    private String deadline;
    private String priority;
    private boolean completed;

    public Task(String title, String deadline, String priority) {
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
        this.completed = false;
    }

    public void displayDetails() {
        System.out.println("[Task] " + title + " | Deadline: " + deadline + " | Priority: " + priority + " | Completed: " + completed);
    }

    public String toFileString() {
        return title + ";" + deadline + ";" + priority + ";" + completed;
    }

    public static Task fromFileString(String line) {
        String[] p = line.split(";");
        Task t = new Task(p[0], p[1], p[2]);
        t.completed = Boolean.parseBoolean(p[3]);
        return t;
    }
}
