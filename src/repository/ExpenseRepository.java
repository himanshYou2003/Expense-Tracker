package repository;

import model.Expense;
import model.Category;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ExpenseRepository {
    private static ExpenseRepository instance;
    private List<Expense> expenses = new ArrayList<>();
    private CategoryRepository categoryRepository;
    
    private ExpenseRepository() {
        this.categoryRepository = CategoryRepository.getInstance();
        loadExpenses();
    }
    
    public static ExpenseRepository getInstance() {
        if (instance == null) {
            synchronized (ExpenseRepository.class) {
                if (instance == null) {
                    instance = new ExpenseRepository();
                }
            }
        }
        return instance;
    }
    
    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveExpenses();
    }
    
    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }
    
    public Expense getExpenseById(String id) {
        return expenses.stream()
                .filter(expense -> expense.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public void updateExpense(Expense expense) {
        deleteExpense(expense.getId());
        expenses.add(expense);
        saveExpenses();
    }
    
    public boolean deleteExpense(String id) {
        boolean removed = expenses.removeIf(expense -> expense.getId().equals(id));
        if (removed) {
            saveExpenses();
        }
        return removed;
    }
    
    public List<Expense> getExpensesByCategory(Category category) {
        return expenses.stream()
                .filter(expense -> expense.getCategory().getId().equals(category.getId()))
                .collect(Collectors.toList());
    }
    
    public List<Expense> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        return expenses.stream()
                .filter(expense -> !expense.getDate().isBefore(startDate) && 
                                 !expense.getDate().isAfter(endDate))
                .collect(Collectors.toList());
    }
    
    public double getTotalExpenses() {
        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }
    
    public Map<Category, Double> getExpensesByCategorySummary() {
        return expenses.stream()
                .collect(Collectors.groupingBy(
                    Expense::getCategory,
                    Collectors.summingDouble(Expense::getAmount)
                ));
    }
    
    public double getMonthlyExpense(int year, int month) {
        return expenses.stream()
                .filter(expense -> expense.getDate().getYear() == year && 
                                 expense.getDate().getMonthValue() == month)
                .mapToDouble(Expense::getAmount)
                .sum();
    }
    
    private void loadExpenses() {
        List<String[]> expensesData = CSVFileHandler.readExpenses();
        Map<String, Category> categoryMap = categoryRepository.getAllCategories().stream()
                .collect(Collectors.toMap(Category::getId, category -> category));
        
        for (String[] row : expensesData) {
            if (row.length >= 6 && !row[0].equals("id")) { // Skip header
                try {
                    String id = row[0];
                    String description = row[1];
                    double amount = Double.parseDouble(row[2]);
                    String categoryId = row[3];
                    LocalDate date = LocalDate.parse(row[4]);
                    String paymentMethod = row[5];
                    
                    Category category = categoryMap.get(categoryId);
                    if (category != null) {
                        Expense expense = new Expense(description, amount, category, date, paymentMethod);
                        expense.setId(id);
                        expenses.add(expense);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing expense data: " + String.join(",", row));
                }
            }
        }
    }
    
    private void saveExpenses() {
        List<String[]> expensesData = new ArrayList<>();
        
        // Add header
        expensesData.add(new String[]{"id", "description", "amount", "category_id", "date", "payment_method"});
        
        // Add expense data
        for (Expense expense : expenses) {
            String[] row = {
                expense.getId(),
                expense.getDescription(),
                String.valueOf(expense.getAmount()),
                expense.getCategory().getId(),
                expense.getDate().toString(),
                expense.getPaymentMethod()
            };
            expensesData.add(row);
        }
        
        CSVFileHandler.writeExpenses(expensesData);
    }
}