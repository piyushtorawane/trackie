package src.main.java.db;

import src.main.java.model.Transaction;
import src.main.java.model.Category;
import src.main.java.model.Budget;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    private static final String DB_URL = "jdbc:sqlite:data/expenses.db";
    private static Connection connection;

    // Initialize database connection
    public static void connect() throws SQLException {
        connection = DriverManager.getConnection(DB_URL);
        createTables();
    }

    // Close database connection
    public static void disconnect() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    // Create tables if they don't exist
    private static void createTables() throws SQLException {
        // Create transactions table
        String createTransactionsTable = "CREATE TABLE IF NOT EXISTS transactions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "amount REAL NOT NULL, " +
                "category TEXT NOT NULL, " +
                "date TEXT NOT NULL, " +
                "description TEXT, " +
                "is_income INTEGER NOT NULL DEFAULT 0" +
                ")";

        // Create categories table
        String createCategoriesTable = "CREATE TABLE IF NOT EXISTS categories (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL UNIQUE, " +
                "type TEXT NOT NULL" +  // "income" or "expense"
                ")";

        // Create budgets table
        String createBudgetsTable = "CREATE TABLE IF NOT EXISTS budgets (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "category TEXT NOT NULL, " +
                "amount REAL NOT NULL, " +
                "month INTEGER NOT NULL, " +
                "year INTEGER NOT NULL" +
                ")";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createTransactionsTable);
            stmt.execute(createCategoriesTable);
            stmt.execute(createBudgetsTable);
            
            // Insert default categories if they don't exist
            insertDefaultCategories();
        }
    }

    // Insert default categories
    private static void insertDefaultCategories() throws SQLException {
        String[] expenseCategories = {"Food", "Travel", "Bills", "Shopping", "Entertainment", "Others"};
        
        for (String category : expenseCategories) {
            String sql = "INSERT OR IGNORE INTO categories (name, type) VALUES (?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, category);
                pstmt.setString(2, "expense");
                pstmt.executeUpdate();
            }
        }
        
        // Insert default income category
        String sql = "INSERT OR IGNORE INTO categories (name, type) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, "Salary");
            pstmt.setString(2, "income");
            pstmt.executeUpdate();
        }
    }

    // Transaction methods
    public static void addTransaction(Transaction transaction) throws SQLException {
        String sql = "INSERT INTO transactions (amount, category, date, description, is_income) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDouble(1, transaction.getAmount());
            pstmt.setString(2, transaction.getCategory());
            pstmt.setString(3, transaction.getDate().toString());
            pstmt.setString(4, transaction.getDescription());
            pstmt.setInt(5, transaction.isIncome() ? 1 : 0);
            pstmt.executeUpdate();
        }
    }

    public static List<Transaction> getAllTransactions() throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY date DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Transaction transaction = new Transaction();
                transaction.setId(rs.getInt("id"));
                transaction.setAmount(rs.getDouble("amount"));
                transaction.setCategory(rs.getString("category"));
                transaction.setDate(LocalDate.parse(rs.getString("date")));
                transaction.setDescription(rs.getString("description"));
                transaction.setIncome(rs.getInt("is_income") == 1);
                transactions.add(transaction);
            }
        }
        return transactions;
    }

    public static void updateTransaction(Transaction transaction) throws SQLException {
        String sql = "UPDATE transactions SET amount = ?, category = ?, date = ?, description = ?, is_income = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDouble(1, transaction.getAmount());
            pstmt.setString(2, transaction.getCategory());
            pstmt.setString(3, transaction.getDate().toString());
            pstmt.setString(4, transaction.getDescription());
            pstmt.setInt(5, transaction.isIncome() ? 1 : 0);
            pstmt.setInt(6, transaction.getId());
            pstmt.executeUpdate();
        }
    }

    public static void deleteTransaction(int id) throws SQLException {
        String sql = "DELETE FROM transactions WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    // Category methods
    public static List<Category> getAllCategories() throws SQLException {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM categories";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                category.setType(rs.getString("type"));
                categories.add(category);
            }
        }
        return categories;
    }

    public static void addCategory(Category category) throws SQLException {
        String sql = "INSERT INTO categories (name, type) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, category.getName());
            pstmt.setString(2, category.getType());
            pstmt.executeUpdate();
        }
    }

    // Budget methods
    public static void addBudget(Budget budget) throws SQLException {
        String sql = "INSERT INTO budgets (category, amount, month, year) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, budget.getCategory());
            pstmt.setDouble(2, budget.getAmount());
            pstmt.setInt(3, budget.getMonth());
            pstmt.setInt(4, budget.getYear());
            pstmt.executeUpdate();
        }
    }

    public static List<Budget> getAllBudgets() throws SQLException {
        List<Budget> budgets = new ArrayList<>();
        String sql = "SELECT * FROM budgets";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Budget budget = new Budget();
                budget.setId(rs.getInt("id"));
                budget.setCategory(rs.getString("category"));
                budget.setAmount(rs.getDouble("amount"));
                budget.setMonth(rs.getInt("month"));
                budget.setYear(rs.getInt("year"));
                budgets.add(budget);
            }
        }
        return budgets;
    }

    public static Budget getBudgetByCategoryAndMonth(String category, int month, int year) throws SQLException {
        String sql = "SELECT * FROM budgets WHERE category = ? AND month = ? AND year = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, category);
            pstmt.setInt(2, month);
            pstmt.setInt(3, year);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Budget budget = new Budget();
                    budget.setId(rs.getInt("id"));
                    budget.setCategory(rs.getString("category"));
                    budget.setAmount(rs.getDouble("amount"));
                    budget.setMonth(rs.getInt("month"));
                    budget.setYear(rs.getInt("year"));
                    return budget;
                }
            }
        }
        return null;
    }

    // Utility methods
    public static double getTotalIncome() throws SQLException {
        String sql = "SELECT SUM(amount) as total FROM transactions WHERE is_income = 1";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.getDouble("total");
        }
    }

    public static double getTotalExpenses() throws SQLException {
        String sql = "SELECT SUM(amount) as total FROM transactions WHERE is_income = 0";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.getDouble("total");
        }
    }

    public static double getTotalByCategory(String category) throws SQLException {
        String sql = "SELECT SUM(amount) as total FROM transactions WHERE category = ? AND is_income = 0";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, category);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.getDouble("total");
            }
        }
    }
}