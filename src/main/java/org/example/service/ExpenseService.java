package org.example.service;
import org.example.dao.ExpenseDAO;
import org.example.model.Expense;
import java.util.List;

public class ExpenseService {
    private ExpenseDAO daoExpense = new ExpenseDAO();
    public void addExpense(String category, double amount, String date) {
        daoExpense.addExpense(new Expense(category, amount, date));
    }
    public void updateExpense(int id, double newAmount) {
        daoExpense.updateExpense(id, newAmount);
    }
    public void deleteExpense(int id) {
        daoExpense.deleteExpense(id);
    }
    public List<Expense> getAllExpenses() {
        return daoExpense.getAllExpenses();
    }
}