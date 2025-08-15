public class Expense {
    private String name;
    private double amount;
    private String linkedTask;

    public Expense(String name, double amount, String linkedTask) {
        this.name = name;
        this.amount = amount;
        this.linkedTask = linkedTask;
    }

    public void displayDetails() {
        System.out.println("[Expense] " + name + " | Amount: $" + amount + (linkedTask.isEmpty() ? "" : " | Linked to: " + linkedTask));
    }

    public String toFileString() {
        return name + ";" + amount + ";" + linkedTask;
    }

    public static Expense fromFileString(String line) {
        String[] p = line.split(";");
        return new Expense(p[0], Double.parseDouble(p[1]), p.length > 2 ? p[2] : "");
    }

    // ✅ Add getter for amount
    public double getAmount() {
        return amount;
    }
}
