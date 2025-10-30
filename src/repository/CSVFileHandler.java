package repository;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CSVFileHandler {
    private static final String DATA_DIR = "data";
    private static final String EXPENSES_FILE = "data/expenses.csv";
    private static final String CATEGORIES_FILE = "data/categories.csv";
    
    static {
        // Create data directory if it doesn't exist
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            System.err.println("Error creating data directory: " + e.getMessage());
        }
    }
    
    public static void writeExpenses(List<String[]> expensesData) {
        writeCSV(EXPENSES_FILE, expensesData);
    }
    
    public static List<String[]> readExpenses() {
        return readCSV(EXPENSES_FILE);
    }
    
    public static void writeCategories(List<String[]> categoriesData) {
        writeCSV(CATEGORIES_FILE, categoriesData);
    }
    
    public static List<String[]> readCategories() {
        return readCSV(CATEGORIES_FILE);
    }
    
    private static void writeCSV(String filename, List<String[]> data) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (String[] row : data) {
                writer.println(String.join(",", escapeCSV(row)));
            }
        } catch (IOException e) {
            System.err.println("Error writing to CSV file: " + e.getMessage());
            throw new RuntimeException("Failed to write CSV file", e);
        }
    }
    
    private static List<String[]> readCSV(String filename) {
        List<String[]> data = new ArrayList<>();
        Path filePath = Paths.get(filename);
        
        // Return empty list if file doesn't exist
        if (!Files.exists(filePath)) {
            return data;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] row = parseCSVLine(line);
                    data.add(row);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
            throw new RuntimeException("Failed to read CSV file", e);
        }
        return data;
    }
    
    private static String[] escapeCSV(String[] fields) {
        String[] escaped = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            String field = fields[i];
            if (field == null) {
                escaped[i] = "";
            } else if (field.contains(",") || field.contains("\"") || field.contains("\n")) {
                escaped[i] = "\"" + field.replace("\"", "\"\"") + "\"";
            } else {
                escaped[i] = field;
            }
        }
        return escaped;
    }
    
    private static String[] parseCSVLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++; // Skip next quote
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                fields.add(field.toString());
                field.setLength(0); // Clear the buffer
            } else {
                field.append(c);
            }
        }
        fields.add(field.toString());
        
        return fields.toArray(new String[0]);
    }
    
    public static boolean fileExists(String filename) {
        return Files.exists(Paths.get(filename));
    }
}