package ui;

import dao.ExpenseDAO;
import java.sql.ResultSet;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;
import java.util.Map;
import java.util.HashMap;
public class ChartGenerator {

    public static void showPieChart(ExpenseDAO dao, int userId) {

        try {
             Map<String, Double> data = dao.getCategoryData(userId);

            DefaultPieDataset dataset = new DefaultPieDataset();
             for (Map.Entry<String, Double> entry : data.entrySet()) {
                dataset.setValue(entry.getKey(), entry.getValue());
            }
            JFreeChart chart = ChartFactory.createPieChart(
                    "Expense Distribution",
                    dataset,
                    true,
                    true,
                    false);

            ChartFrame frame = new ChartFrame("Expense Pie Chart", chart);
            frame.setSize(600, 600);
            frame.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
