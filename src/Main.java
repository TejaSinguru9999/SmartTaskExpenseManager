import java.util.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static User currentUser;
    private static ArrayList<Task> tasks = new ArrayList<>();
    private static ArrayList<Expense> expenses = new ArrayList<>();

    public static void main(String[] args) {
        FileHandler.loadTasks(tasks);
        FileHandler.loadExpenses(expenses);

        System.out.println("=== SMART TASK & EXPENSE MANAGER ===");
        loginMenu();
    }

    private static void loginMenu() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        currentUser = new User(username, password);
        System.out.println("Welcome, " + currentUser.getUsername() + "!");
        mainMenu();
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Add Expense");
            System.out.println("4. View Expenses");
            System.out.println("5. Generate Report");
            System.out.println("6. Save & Exit");
            System.out.print("Choose: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> addExpense();
                case 4 -> viewExpenses();
                case 5 -> new ReportGenerator(tasks, expenses).generate();
                case 6 -> exitProgram();
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addTask() {
        System.out.print("Task title: ");
        String title = sc.nextLine();
        System.out.print("Deadline (YYYY-MM-DD): ");
        String deadline = sc.nextLine();
        System.out.print("Priority (Low/Medium/High): ");
        String priority = sc.nextLine();

        tasks.add(new Task(title, deadline, priority));
        System.out.println("Task added successfully!");
    }

    private static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        for (Task t : tasks) t.displayDetails();
    }

    private static void addExpense() {
        System.out.print("Expense name: ");
        String name = sc.nextLine();
        System.out.print("Amount: ");
        double amount = getDoubleInput();
        System.out.print("Linked Task (optional): ");
        String linkedTask = sc.nextLine();

        expenses.add(new Expense(name, amount, linkedTask));
        System.out.println("Expense added successfully!");
    }

    private static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        for (Expense e : expenses) e.displayDetails();
    }

    private static void exitProgram() {
        FileHandler.saveTasks(tasks);
        FileHandler.saveExpenses(expenses);
        System.out.println("Data saved. Goodbye!");
        System.exit(0);
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }
}
