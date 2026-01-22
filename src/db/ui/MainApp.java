package db.ui;

import javax.swing.SwingUtilities;

public class MainApp {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            ExpenseSwingUI ui = new ExpenseSwingUI();
            ui.setVisible(true);
        });
    }
}
