package db.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import db.DB;
import db.model.Expense;

public class ExpenseDAO {

    public boolean addExpense(Expense expense) {
        String sql = "INSERT INTO expenses (title, amount, category, expense_date) VALUES (?, ?, ?, ?)";

        try {
            Connection con = DB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, expense.getTitle());
            ps.setDouble(2, expense.getAmount());
            ps.setString(3, expense.getCategory());
            ps.setString(4, expense.getDate());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
