import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String TASK_FILE = "data/tasks.txt";
    private static final String EXPENSE_FILE = "data/expenses.txt";

    public static void saveTasks(ArrayList<Task> tasks) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TASK_FILE))) {
            for (Task t : tasks) bw.write(t.toFileString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public static void saveExpenses(ArrayList<Expense> expenses) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(EXPENSE_FILE))) {
            for (Expense e : expenses) bw.write(e.toFileString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    public static void loadTasks(ArrayList<Task> tasks) {
        File file = new File(TASK_FILE);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) tasks.add(Task.fromFileString(line));
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }

    public static void loadExpenses(ArrayList<Expense> expenses) {
        File file = new File(EXPENSE_FILE);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) expenses.add(Expense.fromFileString(line));
        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
    }
}
