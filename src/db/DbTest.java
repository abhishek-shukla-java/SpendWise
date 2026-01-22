package db;

import db.DB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DbTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== DAILY EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. View Total Expense");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addExpense(sc);
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    deleteExpense(sc);
                    break;
                case 4:
                    viewTotalExpense();
                    break;
                case 0:
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }

    // ADD EXPENSE
    private static void addExpense(Scanner sc) {
        try {
            Connection con = DB.getConnection();

            sc.nextLine(); // clear buffer

            System.out.print("Enter title: ");
            String title = sc.nextLine();

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();

            sc.nextLine();
            System.out.print("Enter category: ");
            String category = sc.nextLine();

            System.out.print("Enter date (YYYY-MM-DD): ");
            String expenseDate = sc.next();

            String sql =
                "INSERT INTO expenses (title, amount, category, expense_date) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, title);
            ps.setDouble(2, amount);
            ps.setString(3, category);
            ps.setString(4, expenseDate);

            ps.executeUpdate();
            System.out.println("Expense added successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW EXPENSES
    private static void viewExpenses() {
        try {
            Connection con = DB.getConnection();

            String sql = "SELECT * FROM expenses";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\nID | Title | Amount | Category | Date");
            System.out.println("-------------------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getDouble("amount") + " | " +
                        rs.getString("category") + " | " +
                        rs.getDate("expense_date")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE EXPENSE
    private static void deleteExpense(Scanner sc) {
        try {
            Connection con = DB.getConnection();

            System.out.print("Enter expense ID to delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM expenses WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense deleted successfully");
            } else {
                System.out.println("Expense ID not found");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // TOTAL EXPENSE
    private static void viewTotalExpense() {
        try {
            Connection con = DB.getConnection();

            String sql = "SELECT SUM(amount) AS total FROM expenses";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Total Expense = " + rs.getDouble("total"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
