import service.ExpenseService;
import service.CategoryService;
import model.Expense;
import model.Category;
import utils.DateUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static ExpenseService expenseService = ExpenseService.getInstance();
    private static CategoryService categoryService = CategoryService.getInstance();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Expense Tracker Application ===");
        showMainMenu();
    }

    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Manage Expenses");
            System.out.println("2. Manage Categories");
            System.out.println("3. View Reports");
            System.out.println("4. Quick Stats");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    manageExpenses();
                    break;
                case 2:
                    manageCategories();
                    break;
                case 3:
                    viewReports();
                    break;
                case 4:
                    showQuickStats();
                    break;
                case 5:
                    System.out.println("Thank you for using Expense Tracker!");
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void manageExpenses() {
        while (true) {
            System.out.println("\n=== EXPENSE MANAGEMENT ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. View Expenses by Category");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewAllExpenses();
                    break;
                case 3:
                    updateExpense();
                    break;
                case 4:
                    deleteExpense();
                    break;
                case 5:
                    viewExpensesByCategory();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void addExpense() {
        try {
            System.out.print("Enter description: ");
            String description = scanner.nextLine();
            
            System.out.print("Enter amount: ");
            double amount = getDoubleInput();
            
            System.out.print("Enter category: ");
            String category = scanner.nextLine();
            
            System.out.print("Enter date (YYYY-MM-DD) or press enter for today: ");
            String dateInput = scanner.nextLine();
            LocalDate date = dateInput.isEmpty() ? LocalDate.now() : DateUtils.parseDate(dateInput);
            
            System.out.print("Enter payment method: ");
            String paymentMethod = scanner.nextLine();

            expenseService.addExpense(description, amount, category, date, paymentMethod);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllExpenses() {
        List<Expense> expenses = expenseService.getAllExpenses();
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
        } else {
            System.out.println("\n=== ALL EXPENSES ===");
            expenses.forEach(System.out::println);
            System.out.printf("\nTotal Expenses: ₹%.2f\n", expenseService.getTotalExpenses());
        }
    }

    private static void updateExpense() {
        viewAllExpenses();
        System.out.print("Enter expense ID to update: ");
        String id = scanner.nextLine();

        try {
            System.out.print("Enter new description (press enter to skip): ");
            String description = scanner.nextLine();
            description = description.isEmpty() ? null : description;

            System.out.print("Enter new amount (press enter to skip): ");
            String amountInput = scanner.nextLine();
            Double amount = amountInput.isEmpty() ? null : Double.parseDouble(amountInput);

            System.out.print("Enter new category (press enter to skip): ");
            String category = scanner.nextLine();
            category = category.isEmpty() ? null : category;

            System.out.print("Enter new date (YYYY-MM-DD, press enter to skip): ");
            String dateInput = scanner.nextLine();
            LocalDate date = dateInput.isEmpty() ? null : DateUtils.parseDate(dateInput);

            System.out.print("Enter new payment method (press enter to skip): ");
            String paymentMethod = scanner.nextLine();
            paymentMethod = paymentMethod.isEmpty() ? null : paymentMethod;

            boolean success = expenseService.updateExpense(id, description, amount, category, date, paymentMethod);
            if (success) {
                System.out.println("Expense updated successfully!");
            } else {
                System.out.println("Expense not found!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteExpense() {
        viewAllExpenses();
        System.out.print("Enter expense ID to delete: ");
        String id = scanner.nextLine();

        boolean success = expenseService.deleteExpense(id);
        if (success) {
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Expense not found!");
        }
    }

    private static void viewExpensesByCategory() {
        System.out.print("Enter category name: ");
        String categoryName = scanner.nextLine();

        try {
            List<Expense> expenses = expenseService.getExpensesByCategory(categoryName);
            if (expenses.isEmpty()) {
                System.out.println("No expenses found for category: " + categoryName);
            } else {
                System.out.println("\n=== EXPENSES FOR CATEGORY: " + categoryName.toUpperCase() + " ===");
                expenses.forEach(System.out::println);
                
                double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
                System.out.printf("\nTotal for %s: ₹%.2f\n", categoryName, total);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void manageCategories() {
        while (true) {
            System.out.println("\n=== CATEGORY MANAGEMENT ===");
            System.out.println("1. View All Categories");
            System.out.println("2. Add Category");
            System.out.println("3. Update Category");
            System.out.println("4. Delete Category");
            System.out.println("5. Search Categories");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    viewAllCategories();
                    break;
                case 2:
                    addCategory();
                    break;
                case 3:
                    updateCategory();
                    break;
                case 4:
                    deleteCategory();
                    break;
                case 5:
                    searchCategories();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void viewAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        if (categories.isEmpty()) {
            System.out.println("No categories found.");
        } else {
            System.out.println("\n=== ALL CATEGORIES ===");
            categories.forEach(System.out::println);
        }
    }

    private static void addCategory() {
        try {
            System.out.print("Enter category name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter category description: ");
            String description = scanner.nextLine();

            categoryService.addCategory(name, description);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateCategory() {
        viewAllCategories();
        System.out.print("Enter category ID to update: ");
        String id = scanner.nextLine();

        try {
            System.out.print("Enter new name (press enter to skip): ");
            String name = scanner.nextLine();
            name = name.isEmpty() ? null : name;

            System.out.print("Enter new description (press enter to skip): ");
            String description = scanner.nextLine();
            description = description.isEmpty() ? null : description;

            boolean success = categoryService.updateCategory(id, name, description);
            if (success) {
                System.out.println("Category updated successfully!");
            } else {
                System.out.println("Category not found!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteCategory() {
        viewAllCategories();
        System.out.print("Enter category ID to delete: ");
        String id = scanner.nextLine();

        try {
            boolean success = categoryService.deleteCategory(id);
            if (success) {
                System.out.println("Category deleted successfully!");
            } else {
                System.out.println("Category not found!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchCategories() {
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();

        List<Category> categories = categoryService.searchCategories(keyword);
        if (categories.isEmpty()) {
            System.out.println("No categories found matching: " + keyword);
        } else {
            System.out.println("\n=== SEARCH RESULTS ===");
            categories.forEach(System.out::println);
        }
    }

    private static void viewReports() {
        while (true) {
            System.out.println("\n=== REPORTS ===");
            System.out.println("1. Category-wise Summary");
            System.out.println("2. Monthly Expense Report");
            System.out.println("3. Date Range Report");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    showCategorySummary();
                    break;
                case 2:
                    showMonthlyReport();
                    break;
                case 3:
                    showDateRangeReport();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void showCategorySummary() {
        Map<Category, Double> summary = expenseService.getCategoryWiseSummary();
        if (summary.isEmpty()) {
            System.out.println("No expenses found.");
        } else {
            System.out.println("\n=== CATEGORY-WISE SUMMARY ===");
            summary.forEach((category, amount) -> 
                System.out.printf("%s: ₹%.2f\n", category.getName(), amount));
            
            double total = summary.values().stream().mapToDouble(Double::doubleValue).sum();
            System.out.printf("\nGrand Total: ₹%.2f\n", total);
        }
    }

    private static void showMonthlyReport() {
        System.out.print("Enter year (e.g., 2024): ");
        int year = getIntInput();
        
        System.out.print("Enter month (1-12): ");
        int month = getIntInput();

        try {
            double monthlyExpense = expenseService.getMonthlyExpense(year, month);
            System.out.printf("\nMonthly Expense for %d-%02d: ₹%.2f\n", year, month, monthlyExpense);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void showDateRangeReport() {
        try {
            System.out.print("Enter start date (YYYY-MM-DD): ");
            LocalDate startDate = DateUtils.parseDate(scanner.nextLine());
            
            System.out.print("Enter end date (YYYY-MM-DD): ");
            LocalDate endDate = DateUtils.parseDate(scanner.nextLine());

            List<Expense> expenses = expenseService.getExpensesByDateRange(startDate, endDate);
            if (expenses.isEmpty()) {
                System.out.println("No expenses found in the given date range.");
            } else {
                System.out.println("\n=== EXPENSES FROM " + startDate + " TO " + endDate + " ===");
                expenses.forEach(System.out::println);
                
                double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
                System.out.printf("\nTotal for period: ₹%.2f\n", total);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void showQuickStats() {
        System.out.println("\n=== QUICK STATISTICS ===");
        
        double totalExpenses = expenseService.getTotalExpenses();
        double currentMonthExpense = expenseService.getCurrentMonthExpense();
        double currentYearExpense = expenseService.getCurrentYearExpense();
        
        System.out.printf("Total Expenses: ₹%.2f\n", totalExpenses);
        System.out.printf("Current Month Expense: ₹%.2f\n", currentMonthExpense);
        System.out.printf("Current Year Expense: ₹%.2f\n", currentYearExpense);
        
        // Show top categories
        Map<Category, Double> categorySummary = expenseService.getCategoryWiseSummary();
        if (!categorySummary.isEmpty()) {
            System.out.println("\nTop Spending Categories:");
            categorySummary.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(3)
                .forEach(entry -> 
                    System.out.printf("  %s: ₹%.2f\n", entry.getKey().getName(), entry.getValue()));
        }
        
        // Show recent expenses
        List<Expense> recentExpenses = expenseService.getAllExpenses().stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .limit(5)
                .toList();
        
        if (!recentExpenses.isEmpty()) {
            System.out.println("\nRecent Expenses:");
            recentExpenses.forEach(expense -> 
                System.out.printf("  %s: ₹%.2f (%s)\n", 
                    expense.getDescription(), 
                    expense.getAmount(), 
                    expense.getDate()));
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a valid amount: ");
            }
        }
    }
}