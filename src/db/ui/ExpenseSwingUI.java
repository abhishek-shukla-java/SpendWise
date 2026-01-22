package db.ui;


import db.DB;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ExpenseSwingUI extends JFrame {

    JTextField titleField, amountField, categoryField, dateField;
    JTextArea outputArea;

    public ExpenseSwingUI() {

        setTitle("Daily Expense Tracker");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        formPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        formPanel.add(titleField);

        formPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        formPanel.add(amountField);

        formPanel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        formPanel.add(categoryField);

        formPanel.add(new JLabel("Expense Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        formPanel.add(dateField);

        JButton addBtn = new JButton("Add Expense");
        JButton viewBtn = new JButton("View Expenses");

        formPanel.add(addBtn);
        formPanel.add(viewBtn);

        add(formPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addExpense());
        viewBtn.addActionListener(e -> viewExpenses());
    }

    private void addExpense() {
        try {
            Connection con = DB.getConnection();

            String sql =
                "INSERT INTO expenses (title, amount, category, expense_date) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, titleField.getText());
            ps.setDouble(2, Double.parseDouble(amountField.getText()));
            ps.setString(3, categoryField.getText());
            ps.setString(4, dateField.getText());

            ps.executeUpdate();
            outputArea.setText("Expense added successfully\n");

            con.close();
        } catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }

    private void viewExpenses() {
        try {
            Connection con = DB.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM expenses");
            ResultSet rs = ps.executeQuery();

            outputArea.setText("ID | Title | Amount | Category | Date\n");
            outputArea.append("-------------------------------------------\n");

            while (rs.next()) {
                outputArea.append(
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getDouble("amount") + " | " +
                        rs.getString("category") + " | " +
                        rs.getDate("expense_date") + "\n"
                );
            }

            con.close();
        } catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }
}
