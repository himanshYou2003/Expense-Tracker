package service;

import model.Expense;
import model.Category;
import repository.ExpenseRepository;
import repository.CategoryRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class ExpenseService {
    private static ExpenseService instance;
    private ExpenseRepository expenseRepository;
    private CategoryRepository categoryRepository;

    private ExpenseService() {
        this.expenseRepository = ExpenseRepository.getInstance();
        this.categoryRepository = CategoryRepository.getInstance();
    }

    public static ExpenseService getInstance() {
        if (instance == null) {
            synchronized (ExpenseService.class) {
                if (instance == null) {
                    instance = new ExpenseService();
                }
            }
        }
        return instance;
    }

    public void addExpense(String description, double amount, String categoryName, 
                          LocalDate date, String paymentMethod) {
        Category category = categoryRepository.getCategoryByName(categoryName);
        if (category == null) {
            throw new IllegalArgumentException("Category not found: " + categoryName);
        }
        
        Expense expense = new Expense(description, amount, category, date, paymentMethod);
        expenseRepository.addExpense(expense);
        System.out.println("Expense added successfully!");
    }

    public List<Expense> getAllExpenses() {
        return expenseRepository.getAllExpenses();
    }

    public Expense getExpenseById(String id) {
        return expenseRepository.getExpenseById(id);
    }

    public boolean updateExpense(String id, String description, Double amount, 
                               String categoryName, LocalDate date, String paymentMethod) {
        Expense expense = expenseRepository.getExpenseById(id);
        if (expense == null) {
            return false;
        }

        if (description != null) expense.setDescription(description);
        if (amount != null) expense.setAmount(amount);
        if (categoryName != null) {
            Category category = categoryRepository.getCategoryByName(categoryName);
            if (category != null) expense.setCategory(category);
        }
        if (date != null) expense.setDate(date);
        if (paymentMethod != null) expense.setPaymentMethod(paymentMethod);

        expenseRepository.updateExpense(expense);
        return true;
    }

    public boolean deleteExpense(String id) {
        return expenseRepository.deleteExpense(id);
    }

    public List<Expense> getExpensesByCategory(String categoryName) {
        Category category = categoryRepository.getCategoryByName(categoryName);
        if (category == null) {
            throw new IllegalArgumentException("Category not found: " + categoryName);
        }
        return expenseRepository.getExpensesByCategory(category);
    }

    public List<Expense> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        return expenseRepository.getExpensesByDateRange(startDate, endDate);
    }

    public double getTotalExpenses() {
        return expenseRepository.getTotalExpenses();
    }

    public Map<Category, Double> getCategoryWiseSummary() {
        return expenseRepository.getExpensesByCategorySummary();
    }

    public double getMonthlyExpense(int year, int month) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        
        return expenseRepository.getExpensesByDateRange(startDate, endDate)
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Additional method to get expenses for current month
    public double getCurrentMonthExpense() {
        LocalDate now = LocalDate.now();
        return getMonthlyExpense(now.getYear(), now.getMonthValue());
    }

    // Additional method to get expenses for current year
    public double getCurrentYearExpense() {
        LocalDate now = LocalDate.now();
        LocalDate startDate = LocalDate.of(now.getYear(), 1, 1);
        LocalDate endDate = LocalDate.of(now.getYear(), 12, 31);
        
        return expenseRepository.getExpensesByDateRange(startDate, endDate)
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }
}