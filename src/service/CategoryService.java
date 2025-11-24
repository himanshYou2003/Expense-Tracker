package service;

import model.Category;
import model.Expense;
import repository.CategoryRepository; 
import service.ExpenseService;
import java.util.List;

public class CategoryService {
    private static CategoryService instance;
    private CategoryRepository categoryRepository;

    private CategoryService() {
        this.categoryRepository = CategoryRepository.getInstance();
    }

    public static CategoryService getInstance() {
        if (instance == null) {
            synchronized (CategoryService.class) {
                if (instance == null) {
                    instance = new CategoryService();
                }
            }
        }
        return instance;
    }

    public void addCategory(String name, String description) {
        if (categoryRepository.getCategoryByName(name) != null) {
            throw new IllegalArgumentException("Category with name '" + name + "' already exists");
        }
        
        Category category = new Category(name, description);
        categoryRepository.addCategory(category);
        System.out.println("Category added successfully!");
    }

    public List<Category> getAllCategories() {
        return categoryRepository.getAllCategories();
    }

    public Category getCategoryById(String id) {
        return categoryRepository.getCategoryById(id);
    }

    public Category getCategoryByName(String name) {
        return categoryRepository.getCategoryByName(name);
    }

    public boolean updateCategory(String id, String name, String description) {
        Category category = categoryRepository.getCategoryById(id);
        if (category == null) {
            return false;
        }

        if (name != null) category.setName(name);
        if (description != null) category.setDescription(description);

        categoryRepository.updateCategory(category);
        return true;
    }

    public boolean deleteCategory(String id) {
        return categoryRepository.deleteCategory(id);
    }

    public List<Category> searchCategories(String keyword) {
        return categoryRepository.searchCategories(keyword);
    }

    // Additional method to get category usage count
    public int getCategoryUsageCount(String categoryId) {
        ExpenseService expenseService = ExpenseService.getInstance();
        List<Expense> expenses = expenseService.getAllExpenses();
        
        return (int) expenses.stream()
                .filter(expense -> expense.getCategory().getId().equals(categoryId))
                .count();
    }

    // Additional method to check if category exists by name
    public boolean categoryExists(String name) {
        return categoryRepository.getCategoryByName(name) != null;
    }

    // Additional method to get default categories
    public List<Category> getDefaultCategories() {
        return categoryRepository.getAllCategories().stream()
                .filter(category -> isDefaultCategory(category.getName()))
                .toList();
    }

    private boolean isDefaultCategory(String categoryName) {
        String[] defaultCategories = {
            "Food", "Transportation", "Entertainment", "Utilities",
            "Healthcare", "Shopping", "Education", "Other"
        };
        
        for (String defaultCat : defaultCategories) {
            if (defaultCat.equalsIgnoreCase(categoryName)) {
                return true;
            }
        }
        return false;
    }
}