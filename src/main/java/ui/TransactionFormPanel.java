package src.main.java.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import src.main.java.model.Transaction;
import src.main.java.db.DatabaseHelper;
import java.sql.SQLException;

public class TransactionFormPanel extends JPanel {
    private JTextField amountField;
    private JComboBox<String> categoryComboBox;
    private JTextField dateField;
    private JTextField descriptionField;
    private JCheckBox incomeCheckBox;
    private JButton saveButton;
    private JButton cancelButton;
    private DashboardPanel dashboardPanel;
    
    // Default categories
    private static final String[] DEFAULT_CATEGORIES = {
        "Food", "Travel", "Bills", "Shopping", "Entertainment", "Others", "Salary"
    };
    
    public TransactionFormPanel(DashboardPanel dashboardPanel) {
        this.dashboardPanel = dashboardPanel;
        initializeComponents();
        layoutComponents();
        addEventListeners();
    }
    
    private void initializeComponents() {
        amountField = new JTextField(15);
        categoryComboBox = new JComboBox<>(DEFAULT_CATEGORIES);
        dateField = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")), 10);
        descriptionField = new JTextField(20);
        incomeCheckBox = new JCheckBox("Income");
        saveButton = new JButton("Save Transaction");
        cancelButton = new JButton("Cancel");
        
        // Style components
        Font labelFont = new Font("Arial", Font.PLAIN, 14);
        amountField.setFont(labelFont);
        categoryComboBox.setFont(labelFont);
        dateField.setFont(labelFont);
        descriptionField.setFont(labelFont);
        
        // Button styling
        saveButton.setBackground(new Color(76, 175, 80)); // Green
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        
        cancelButton.setBackground(new Color(244, 67, 54)); // Red
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
    }
    
    private void layoutComponents() {
        setLayout(new GridBagLayout());
        setBackground(new Color(18, 18, 18)); // Dark background
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Title
        JLabel titleLabel = new JLabel("Add New Transaction");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Amount
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        amountLabel.setForeground(Color.WHITE);
        add(amountLabel, gbc);
        
        gbc.gridx = 1;
        add(amountField, gbc);
        
        // Category
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        categoryLabel.setForeground(Color.WHITE);
        add(categoryLabel, gbc);
        
        gbc.gridx = 1;
        add(categoryComboBox, gbc);
        
        // Date
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        dateLabel.setForeground(Color.WHITE);
        add(dateLabel, gbc);
        
        gbc.gridx = 1;
        add(dateField, gbc);
        
        // Description
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel descriptionLabel = new JLabel("Description:");
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        descriptionLabel.setForeground(Color.WHITE);
        add(descriptionLabel, gbc);
        
        gbc.gridx = 1;
        add(descriptionField, gbc);
        
        // Income checkbox
        gbc.gridx = 0; gbc.gridy = 5;
        add(incomeCheckBox, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(new Color(18, 18, 18));
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(buttonPanel, gbc);
    }
    
    private void addEventListeners() {
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveTransaction();
            }
        });
        
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
    }
    
    private void saveTransaction() {
        try {
            // Validate input
            double amount = Double.parseDouble(amountField.getText());
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Amount must be greater than zero.", 
                                            "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String category = (String) categoryComboBox.getSelectedItem();
            String description = descriptionField.getText();
            
            // Parse date
            LocalDate date = LocalDate.parse(dateField.getText(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            
            // Create transaction
            boolean isIncome = incomeCheckBox.isSelected();
            Transaction transaction = new Transaction(amount, category, date, description, isIncome);
            
            // Save to database
            DatabaseHelper.addTransaction(transaction);
            
            // Show success message
            JOptionPane.showMessageDialog(this, "Transaction saved successfully!", 
                                        "Success", JOptionPane.INFORMATION_MESSAGE);
            
            // Clear form
            clearForm();
            
            // Update dashboard
            dashboardPanel.updateDashboard();
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount.", 
                                        "Invalid Input", JOptionPane.WARNING_MESSAGE);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid date in YYYY-MM-DD format.", 
                                        "Invalid Date", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), 
                                        "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving transaction: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearForm() {
        amountField.setText("");
        categoryComboBox.setSelectedIndex(0);
        dateField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        descriptionField.setText("");
        incomeCheckBox.setSelected(false);
    }
}