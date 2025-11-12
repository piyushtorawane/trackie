package src.main.java.model;

public class Budget {
    private int id;
    private String category;
    private double amount;
    private int month; // 1-12
    private int year;

    // Constructors
    public Budget() {
    }

    public Budget(String category, double amount, int month, int year) {
        this.category = category;
        this.amount = amount;
        this.month = month;
        this.year = year;
    }

    public Budget(int id, String category, double amount, int month, int year) {
        this.id = id;
        this.category = category;
        this.amount = amount;
        this.month = month;
        this.year = year;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Budget{" +
                "id=" + id +
                ", category='" + category + '\'' +
                ", amount=" + amount +
                ", month=" + month +
                ", year=" + year +
                '}';
    }
}