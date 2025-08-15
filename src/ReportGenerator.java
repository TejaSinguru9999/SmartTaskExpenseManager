import java.util.ArrayList;

public class ReportGenerator {
    private ArrayList<Task> tasks;
    private ArrayList<Expense> expenses;

    public ReportGenerator(ArrayList<Task> tasks, ArrayList<Expense> expenses) {
        this.tasks = tasks;
        this.expenses = expenses;
    }

    public void generate() {
        System.out.println("\n=== REPORT ===");
        System.out.println("Total Tasks: " + tasks.size());
        System.out.println("Total Expenses: $" + expenses.stream().mapToDouble(Expense::getAmount).sum());
        System.out.println("================");
    }
}
