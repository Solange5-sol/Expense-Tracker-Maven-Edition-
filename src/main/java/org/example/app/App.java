package org.example.app;
import org.example.model.Expense;
import org.example.service.ExpenseService;
import java.util.List;
import java.util.Scanner;
public class App {
    private static Scanner sc = new Scanner(System.in);
    private static final ExpenseService service =new ExpenseService();
    public static void main(String[] args) {
        System.out.println("Welcome to the Expense Tracker");

        while (true) {
            System.out.println("1. Add Expense");
            System.out.println("2. Update Expense");
            System.out.println("3. Delete Expense");
            System.out.println("4. View All Expenses");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    System.out.print("Amount: ");
                    double amount = Double.parseDouble(sc.nextLine());
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    service.addExpense(category, amount, date);
                    System.out.println("Expense added successfully!");
                }
                case 2 -> {
                    System.out.print("Expense ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("New Amount: ");
                    double amount = Double.parseDouble(sc.nextLine());
                    service.updateExpense(id, amount);
                    System.out.println("Expense updated successfully!");
                }
                case 3 -> {
                    System.out.print("Expense ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    service.deleteExpense(id);
                    System.out.println("Expense deleted successfully!");
                }
                case 4 -> {
                    List<Expense> expenses = service.getAllExpenses();
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses found.");
                    } else {
                        expenses.forEach(System.out::println);
                    }
                }
                case 5 -> {
                    System.out.println("GOODBYE!");
                    System.exit(0);
                }
                default -> System.out.println("Wrong choice");
            }
        }
    }
}