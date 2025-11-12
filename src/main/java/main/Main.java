package src.main.java.main;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import src.main.java.db.DatabaseHelper;

public class Main {
    
    public static void main(String[] args) {
        // Connect to database
        try {
            DatabaseHelper.connect();
        } catch (SQLException e) {
            System.err.println("Failed to connect to database: " + e.getMessage());
            // Continue anyway, app can run without persistence
        }

        // Set up the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                createAndShowGUI();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private static void createAndShowGUI() {
        // Create and set up the window
        JFrame frame = new JFrame("Trackie - Expense Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setLocationRelativeTo(null); // Center the window

        // Create a panel for the main content
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        
        // Add a label to the panel
        JLabel label = new JLabel("Welcome to Trackie Expense Tracker!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(label, BorderLayout.CENTER);

        // Add the panel to the frame
        frame.add(panel);

        // Display the window
        frame.setVisible(true);
    }
}