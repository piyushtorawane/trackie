import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Expense {
    private String description;
    private double amount;
    private LocalDate date;
    private String category;

    public Expense(String description, double amount, LocalDate date, String category) {
        this.description = description;
        this.amount = amount;
        this.date = date;
        this.category = category;
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    // Setters
    public void setDescription(String description) {
        this.description = description;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return String.format("%s | $%.2f | %s | %s", 
                            date.format(formatter), amount, category, description);
    }
    
    // Additional utility methods
    public String toFormattedString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        return String.format("%s - %s: $%.2f (%s)", 
                            date.format(formatter), description, amount, category);
    }
    
    // For sorting by date
    public boolean isAfter(Expense other) {
        return this.date.isAfter(other.date);
    }
    
    // For sorting by amount
    public boolean isGreaterThan(Expense other) {
        return this.amount > other.amount;
    }
}