// Expense.java
package model;

import java.time.LocalDate;
import java.util.UUID;

public class Expense {
    private String id;
    private String description;
    private double amount;
    private Category category;
    private LocalDate date;
    private String paymentMethod;

    public Expense(String description, double amount, Category category, LocalDate date, String paymentMethod) {
        this.id = UUID.randomUUID().toString();
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.paymentMethod = paymentMethod;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    @Override
    public String toString() {
        return String.format("ID: %s | Date: %s | Description: %s | Amount: ₹%.2f | Category: %s | Payment: %s",
                id, date, description, amount, category.getName(), paymentMethod);
    }
}