package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseDAO {

    // PIE CHART DATA
    public Map<String, Double> getCategoryData(int userId) {

        Map<String, Double> data = new HashMap<>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT category, SUM(amount) AS total FROM expenses WHERE user_id=? GROUP BY category";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                data.put(rs.getString("category"), rs.getDouble("total"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    // ADD EXPENSE
    public void addExpense(int userId, String title, double amount, String category, String date) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO expenses(user_id, title, amount, category, date) VALUES(?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, title);
            ps.setDouble(3, amount);
            ps.setString(4, category);
            ps.setString(5, date);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ADD INCOME
    public void addIncome(int userId, double amount, String date) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO income(user_id, amount, date) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setDouble(2, amount);
            ps.setString(3, date);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // TOTAL EXPENSE
    public double getTotalExpense(int userId) {

        double total = 0;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT SUM(amount) FROM expenses WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    // TOTAL INCOME
    public double getTotalIncome(int userId) {

        double total = 0;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT SUM(amount) FROM income WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    // DELETE EXPENSE
    public void deleteExpense(int id, int userId) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM expenses WHERE id=? AND user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setInt(2, userId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE EXPENSE
    public void updateExpense(int id, String title, double amount, String category, String date, int userId) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE expenses SET title=?, amount=?, category=?, date=? WHERE id=? AND user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, title);
            ps.setDouble(2, amount);
            ps.setString(3, category);
            ps.setString(4, date);
            ps.setInt(5, id);
            ps.setInt(6, userId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE INCOME (FIXED)
    public void deleteIncome(int id, int userId) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM income WHERE id=? AND user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setInt(2, userId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE INCOME
    public void updateIncome(int id, double amount, String date, int userId) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE income SET amount=?, date=? WHERE id=? AND user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setString(2, date);
            ps.setInt(3, id);
            ps.setInt(4, userId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // EXPENSE LIST
    public List<String[]> getExpenseList(int userId) {

        List<String[]> list = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT title, amount, category, date FROM expenses WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[] {
                        rs.getString("title"),
                        String.valueOf(rs.getDouble("amount")),
                        rs.getString("category"),
                        rs.getString("date")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
     
    public List<String[]> getIncomeList(int userId) {

        List<String[]> list = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT id, amount, date FROM income WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[] {
                        String.valueOf(rs.getInt("id")),
                        String.valueOf(rs.getDouble("amount")),
                        rs.getString("date")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}