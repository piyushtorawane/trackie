package src.main.java.ui;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import src.main.java.db.DatabaseHelper;

public class MainWindow extends JFrame {
    private DashboardPanel dashboardPanel;
    private TransactionFormPanel transactionFormPanel;
    private JTabbedPane tabbedPane;
    
    public MainWindow() {
        initializeComponents();
        layoutComponents();
        setupWindow();
    }
    
    private void initializeComponents() {
        dashboardPanel = new DashboardPanel();
        transactionFormPanel = new TransactionFormPanel(dashboardPanel);
        tabbedPane = new JTabbedPane();
        
        // Style the tabbed pane
        tabbedPane.setBackground(new Color(30, 30, 30));
        tabbedPane.setForeground(Color.WHITE);
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 14));
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        // Add tabs
        tabbedPane.addTab("Dashboard", dashboardPanel);
        tabbedPane.addTab("Add Transaction", transactionFormPanel);
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private void setupWindow() {
        setTitle("Trackie - Expense Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null); // Center the window
        setBackground(new Color(18, 18, 18)); // Dark background
        
        // Set the look and feel to Nimbus for a modern appearance
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // If Nimbus is not available, use the default look and feel
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    
    public static void main(String[] args) {
        // Connect to database
        try {
            DatabaseHelper.connect();
        } catch (SQLException e) {
            System.err.println("Failed to connect to database: " + e.getMessage());
            // Continue anyway, app can run without persistence
        }
        
        // Create and show the main window
        SwingUtilities.invokeLater(() -> {
            try {
                new MainWindow().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}