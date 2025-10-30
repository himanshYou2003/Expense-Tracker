package repository;

import model.Category;
import java.util.*;
import java.util.stream.Collectors;

public class CategoryRepository {
    private static CategoryRepository instance;
    private List<Category> categories = new ArrayList<>();
    private static final List<Category> DEFAULT_CATEGORIES = Arrays.asList(
        new Category("Food", "Groceries and dining out"),
        new Category("Transportation", "Public transport, fuel, taxi"),
        new Category("Entertainment", "Movies, games, hobbies"),
        new Category("Utilities", "Electricity, water, internet"),
        new Category("Healthcare", "Medical expenses, insurance"),
        new Category("Shopping", "Clothing, electronics, etc."),
        new Category("Education", "Books, courses, tuition"),
        new Category("Other", "Miscellaneous expenses")
    );
    
    private CategoryRepository() {
        loadCategories();
        if (categories.isEmpty()) {
            initializeDefaultCategories();
        }
    }
    
    public static CategoryRepository getInstance() {
        if (instance == null) {
            synchronized (CategoryRepository.class) {
                if (instance == null) {
                    instance = new CategoryRepository();
                }
            }
        }
        return instance;
    }
    
    public void addCategory(Category category) {
        categories.add(category);
        saveCategories();
    }
    
    public List<Category> getAllCategories() {
        return new ArrayList<>(categories);
    }
    
    public Category getCategoryById(String id) {
        return categories.stream()
                .filter(category -> category.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public Category getCategoryByName(String name) {
        return categories.stream()
                .filter(category -> category.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
    
    public void updateCategory(Category category) {
        deleteCategory(category.getId());
        categories.add(category);
        saveCategories();
    }
    
    public boolean deleteCategory(String id) {
        // Check if category is used in expenses
        if (isCategoryUsed(id)) {
            throw new RuntimeException("Cannot delete category: it is being used by existing expenses");
        }
        
        boolean removed = categories.removeIf(category -> category.getId().equals(id));
        if (removed) {
            saveCategories();
        }
        return removed;
    }
    
    public List<Category> searchCategories(String keyword) {
        return categories.stream()
                .filter(category -> category.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                                  category.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    private boolean isCategoryUsed(String categoryId) {
        ExpenseRepository expenseRepository = ExpenseRepository.getInstance();
        return expenseRepository.getAllExpenses().stream()
                .anyMatch(expense -> expense.getCategory().getId().equals(categoryId));
    }
    
    private void loadCategories() {
        List<String[]> categoriesData = CSVFileHandler.readCategories();
        
        for (String[] row : categoriesData) {
            if (row.length >= 3 && !row[0].equals("id")) { // Skip header
                try {
                    String id = row[0];
                    String name = row[1];
                    String description = row[2];
                    
                    Category category = new Category(name, description);
                    category.setId(id);
                    categories.add(category);
                } catch (Exception e) {
                    System.err.println("Error parsing category data: " + String.join(",", row));
                }
            }
        }
    }
    
    private void saveCategories() {
        List<String[]> categoriesData = new ArrayList<>();
        
        // Add header
        categoriesData.add(new String[]{"id", "name", "description"});
        
        // Add category data
        for (Category category : categories) {
            String[] row = {
                category.getId(),
                category.getName(),
                category.getDescription()
            };
            categoriesData.add(row);
        }
        
        CSVFileHandler.writeCategories(categoriesData);
    }
    
    private void initializeDefaultCategories() {
        for (Category category : DEFAULT_CATEGORIES) {
            categories.add(category);
        }
        saveCategories();
    }
}