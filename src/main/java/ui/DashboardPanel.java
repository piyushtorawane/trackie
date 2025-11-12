package src.main.java.ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import src.main.java.model.Transaction;
import src.main.java.db.DatabaseHelper;
import java.sql.SQLException;

public class DashboardPanel extends JPanel {
    private JLabel totalIncomeLabel;
    private JLabel totalExpensesLabel;
    private JLabel balanceLabel;
    
    public DashboardPanel() {
        initializeComponents();
        layoutComponents();
        updateDashboard();
    }
    
    private void initializeComponents() {
        totalIncomeLabel = new JLabel("$0.00");
        totalExpensesLabel = new JLabel("$0.00");
        balanceLabel = new JLabel("$0.00");
        
        // Style the labels
        Font amountFont = new Font("Arial", Font.BOLD, 20);
        totalIncomeLabel.setFont(amountFont);
        totalExpensesLabel.setFont(amountFont);
        balanceLabel.setFont(amountFont);
        
        totalIncomeLabel.setForeground(Color.GREEN);
        totalExpensesLabel.setForeground(Color.RED);
        balanceLabel.setForeground(Color.BLUE);
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        setBackground(new Color(18, 18, 18)); // Dark background
        
        // Header
        JLabel headerLabel = new JLabel("Dashboard Overview", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(headerLabel, BorderLayout.NORTH);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        contentPanel.setBackground(new Color(18, 18, 18));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        
        // Income panel
        JPanel incomePanel = createSummaryPanel("Total Income", totalIncomeLabel, new Color(46, 125, 50));
        
        // Expenses panel
        JPanel expensesPanel = createSummaryPanel("Total Expenses", totalExpensesLabel, new Color(211, 47, 47));
        
        // Balance panel
        JPanel balancePanel = createSummaryPanel("Current Balance", balanceLabel, new Color(25, 118, 210));
        
        contentPanel.add(incomePanel);
        contentPanel.add(expensesPanel);
        contentPanel.add(balancePanel);
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private JPanel createSummaryPanel(String title, JLabel valueLabel, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(30, 30, 30)); // Dark panel background
        panel.setBorder(BorderFactory.createLineBorder(color, 2));
        
        // Title label
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Value label
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        valueLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(valueLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    public void updateDashboard() {
        try {
            double totalIncome = DatabaseHelper.getTotalIncome();
            double totalExpenses = DatabaseHelper.getTotalExpenses();
            double balance = totalIncome - totalExpenses;
            
            totalIncomeLabel.setText(String.format("$%.2f", totalIncome));
            totalExpensesLabel.setText(String.format("$%.2f", totalExpenses));
            balanceLabel.setText(String.format("$%.2f", balance));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating dashboard: " + e.getMessage(), 
                                        "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}