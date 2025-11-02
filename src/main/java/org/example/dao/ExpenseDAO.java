package org.example.dao;

import org.example.model.Expense;
import org.example.util.DBUtil;
import org.slf4j.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {
    private static final Logger log = LoggerFactory.getLogger(ExpenseDAO.class);
    public void addExpense(Expense e) {
        String sql = "INSERT INTO expenses(category, amount, date) VALUES (?, ?, ?)";
        try (Connection connect = DBUtil.getConnection();
             PreparedStatement st = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            st.setString(1, e.getCategory());
            st.setDouble(2, e.getAmount());
            st.setDate(3, Date.valueOf(e.getDate()));
            st.executeUpdate();

            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    e.setId(rs.getInt(1));
                }
            }

            log.info("Expense added: {}", e);

        } catch (Exception ex) {
            log.error("Error adding expense", ex);
        }
    }
    public void updateExpense(int id, double newAmount) {
        String sql = "UPDATE expenses SET amount = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setDouble(1, newAmount);
            st.setInt(2, id);
            st.executeUpdate();
            log.info("Expense with ID {} updated to amount {}", id, newAmount);

        } catch (Exception ex) {
            log.error("Error updating expense", ex);
        }
    }
    public void deleteExpense(int id) {
        String sql = "DELETE FROM expenses WHERE id = ?";
        try (Connection connect = DBUtil.getConnection();
             PreparedStatement st = connect.prepareStatement(sql)) {

            st.setInt(1, id);
            st.executeUpdate();
            log.info("Expense with ID {} deleted", id);

        } catch (Exception ex) {
            log.error("Error deleting expense", ex);
        }
    }
    public List<Expense> getAllExpenses() {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses ORDER BY date DESC";

        try (Connection connect = DBUtil.getConnection();
             Statement st = connect.createStatement();
             ResultSet res = st.executeQuery(sql)) {

            while (res.next()) {
                Expense e = new Expense(
                        res.getInt("id"),
                        res.getString("category"),
                        res.getDouble("amount"),
                        res.getDate("date").toString()
                );
                expenses.add(e);
            }
            log.info("Retrieved {} expenses", expenses.size());

        } catch (Exception ex) {
            log.error("Failed to retrieve expenses", ex);
        }
        return expenses;
    }
}