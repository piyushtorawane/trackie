import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.Comparator;

public class ExpenseTracker {
    private List<Expense> expenses;

    public ExpenseTracker() {
        this.expenses = new ArrayList<>();
    }

    // Add an expense
    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    // Remove an expense by index
    public boolean removeExpense(int index) {
        if (index >= 0 && index < expenses.size()) {
            expenses.remove(index);
            return true;
        }
        return false;
    }

    // Get all expenses
    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses); // Return a copy to prevent external modification
    }

    // Get expenses by category
    public List<Expense> getExpensesByCategory(String category) {
        return expenses.stream()
                .filter(expense -> expense.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Get expenses by date
    public List<Expense> getExpensesByDate(LocalDate date) {
        return expenses.stream()
                .filter(expense -> expense.getDate().equals(date))
                .collect(Collectors.toList());
    }

    // Get total amount spent
    public double getTotalExpenses() {
        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Get total amount by category
    public double getTotalByCategory(String category) {
        return expenses.stream()
                .filter(expense -> expense.getCategory().equalsIgnoreCase(category))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Get number of expenses
    public int getExpenseCount() {
        return expenses.size();
    }

    // Clear all expenses
    public void clearAllExpenses() {
        expenses.clear();
    }
    
    // Get expenses sorted by date (newest first)
    public List<Expense> getExpensesSortedByDate() {
        List<Expense> sortedExpenses = new ArrayList<>(expenses);
        Collections.sort(sortedExpenses, Comparator.comparing(Expense::getDate).reversed());
        return sortedExpenses;
    }
    
    // Get expenses sorted by amount (highest first)
    public List<Expense> getExpensesSortedByAmount() {
        List<Expense> sortedExpenses = new ArrayList<>(expenses);
        Collections.sort(sortedExpenses, Comparator.comparing(Expense::getAmount).reversed());
        return sortedExpenses;
    }
    
    // Get all unique categories
    public List<String> getAllCategories() {
        return expenses.stream()
                .map(Expense::getCategory)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
    
    // Get expenses within a date range
    public List<Expense> getExpensesInDateRange(LocalDate startDate, LocalDate endDate) {
        return expenses.stream()
                .filter(expense -> !expense.getDate().isBefore(startDate) && 
                                 !expense.getDate().isAfter(endDate))
                .collect(Collectors.toList());
    }
    
    // Get the highest expense
    public Expense getHighestExpense() {
        return expenses.stream()
                .max(Comparator.comparing(Expense::getAmount))
                .orElse(null);
    }
    
    // Get the lowest expense
    public Expense getLowestExpense() {
        return expenses.stream()
                .min(Comparator.comparing(Expense::getAmount))
                .orElse(null);
    }
}