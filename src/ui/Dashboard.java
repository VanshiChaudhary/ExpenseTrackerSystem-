package ui;

import dao.ExpenseDAO;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Dashboard extends JFrame {

    ExpenseDAO dao = new ExpenseDAO();
    int userId = 1; // temporary (we will replace with login later)

    public Dashboard() {

        setTitle("Expense Tracker Dashboard");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ================= TOP PANEL =================
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(30, 30, 30));

        JLabel title = new JLabel("EXPENSE TRACKER");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);

        // ================= CENTER PANEL =================
        JPanel center = new JPanel(new GridLayout(2, 3, 20, 20));
        center.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JButton addExpense = new JButton("Add Expense");
        JButton viewExpense = new JButton("View Expenses");
        JButton addIncome = new JButton("Add Income");
        JButton viewIncome = new JButton("View Income");
        JButton chart = new JButton("Pie Chart");
        JButton exit = new JButton("Logout");

        JButton[] buttons = { addExpense, viewExpense, addIncome, viewIncome, chart, exit };

        for (JButton b : buttons) {
            b.setFont(new Font("Arial", Font.BOLD, 14));
            b.setBackground(new Color(70, 130, 180));
            b.setForeground(Color.WHITE);
        }

        center.add(addExpense);
        center.add(viewExpense);
        center.add(addIncome);
        center.add(viewIncome);
        center.add(chart);
        center.add(exit);

        add(center, BorderLayout.CENTER);

        // ================= ACTIONS =================

        // ADD EXPENSE
        addExpense.addActionListener(e -> {

            String exptitle = JOptionPane.showInputDialog("Title:");
            double amount = Double.parseDouble(JOptionPane.showInputDialog("Amount:"));
            String category = JOptionPane.showInputDialog("Category:");
            String date = JOptionPane.showInputDialog("Date (YYYY-MM-DD):");

            dao.addExpense(userId, exptitle, amount, category, date);

            JOptionPane.showMessageDialog(this, "Expense Added!");
        });

        // ADD INCOME
        addIncome.addActionListener(e -> {

            double amount = Double.parseDouble(JOptionPane.showInputDialog("Income:"));
            String date = JOptionPane.showInputDialog("Date:");

            dao.addIncome(userId, amount, date);

            JOptionPane.showMessageDialog(this, "Income Added!");
        });

        // VIEW EXPENSE
          viewIncome.addActionListener(e -> {

            try {
                List<String[]> data = dao.getIncomeList(userId);

                if (data == null || data.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "No income found!");
                    return;
                }

                String[] cols = { "ID", "Amount", "Date" };

                String[][] tableData = new String[data.size()][3];

                for (int i = 0; i < data.size(); i++) {
                    tableData[i][0] = data.get(i)[0];
                    tableData[i][1] = data.get(i)[1];
                    tableData[i][2] = data.get(i)[2];
                }

                JTable table = new JTable(tableData, cols);

                JFrame frame = new JFrame("Income List");
                frame.setSize(600, 400);
                frame.setLocationRelativeTo(null);
                frame.add(new JScrollPane(table));
                frame.setVisible(true);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error opening income window");
            }
        });

        // VIEW INCOME
        viewIncome.addActionListener(e -> {

            List<String[]> data = dao.getIncomeList(userId);

            String[] cols = { "Amount", "Date" };

            String[][] tableData = new String[data.size()][2];

            for (int i = 0; i < data.size(); i++) {
                tableData[i] = data.get(i);
            }

            JTable table = new JTable(tableData, cols);

            JFrame f = new JFrame("Income");
            f.setSize(500, 300);
            f.add(new JScrollPane(table));
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });

        // PIE CHART
        chart.addActionListener(e -> {
            ChartGenerator.showPieChart(dao, userId);
        });

        // EXIT
        exit.addActionListener(e -> {
            dispose();
            new Login(); // must exist in ui package
        });

        setVisible(true);
    }
}