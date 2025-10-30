# Expense Tracker Application 💰

A comprehensive Java-based expense tracking system with CSV file storage. Track your expenses, manage categories, and generate insightful reports with this easy-to-use console application.

## 📋 Table of Contents
- [Features](#-features)
- [Prerequisites](#-prerequisites)
- [Project Structure](#-project-structure)
- [Installation & Setup](#-installation--setup)
- [How to Run](#-how-to-run)
- [Usage Guide](#-usage-guide)
- [Data Storage](#-data-storage)
- [Troubleshooting](#-troubleshooting)

## ✨ Features

### 💵 Expense Management
- **Add Expenses** - Record expenses with description, amount, category, date, and payment method
- **View All Expenses** - Browse complete expense history with sorting
- **Update Expenses** - Modify existing expense records
- **Delete Expenses** - Remove unwanted expense entries
- **Category-wise Filtering** - View expenses by specific categories

### 📊 Category Management
- **Pre-defined Categories** - 8 default categories (Food, Transportation, Entertainment, etc.)
- **Custom Categories** - Create your own expense categories
- **Search Functionality** - Find categories quickly
- **Safe Deletion** - Prevent deletion of categories with existing expenses

### 📈 Reporting & Analytics
- **Category-wise Summary** - See spending distribution across categories
- **Monthly Reports** - Analyze monthly spending patterns
- **Date Range Reports** - Custom date period analysis
- **Quick Statistics** - Instant overview with top categories and recent expenses

### 🛡️ Technical Features
- **CSV File Storage** - No database setup required
- **Singleton Pattern** - Efficient memory management
- **Input Validation** - Robust error handling
- **Auto-save** - All changes persisted automatically
- **Data Backup** - Easy CSV file backup and restore

## 🛠 Prerequisites

- **Java JDK 8 or higher**
- **No additional dependencies required**

## 📁 Project Structure

```
ExpenseTracker/
├── src/
│   ├── model/
│   │   ├── Expense.java          # Expense data model
│   │   └── Category.java         # Category data model
│   ├── service/
│   │   ├── ExpenseService.java   # Expense business logic (Singleton)
│   │   └── CategoryService.java  # Category business logic (Singleton)
│   ├── repository/
│   │   ├── ExpenseRepository.java    # Expense data persistence (Singleton)
│   │   ├── CategoryRepository.java   # Category data persistence (Singleton)
│   │   └── CSVFileHandler.java       # CSV file operations
│   ├── utils/
│   │   └── DateUtils.java        # Date formatting utilities
│   └── Main.java                 # Application entry point
├── data/                         # Auto-created directory
│   ├── expenses.csv              # Expense data file
│   └── categories.csv            # Category data file
└── README.md                     # This file
```

## 🚀 Installation & Setup

### Step 1: Create Project Directory
```bash
mkdir ExpenseTracker
cd ExpenseTracker
```

### Step 2: Create Package Structure
```bash
mkdir -p src/{model,service,repository,utils}
mkdir data
```

### Step 3: Add Java Files
Copy all the Java files to their respective directories as per the project structure above.

## 🏃 How to Run

### Compile the Application
```bash
# Compile all Java files
javac -d bin src/model/*.java src/repository/*.java src/service/*.java src/utils/*.java src/Main.java
```

### Run the Application
```bash
# Run the application
java -cp bin Main
```

### One-Command Compile & Run (Linux/Mac)
```bash
javac -d bin src/model/*.java src/repository/*.java src/service/*.java src/utils/*.java src/Main.java && java -cp bin Main
```

### One-Command Compile & Run (Windows)
```bash
javac -d bin src/model/*.java src/repository/*.java src/service/*.java src/utils/*.java src/Main.java & java -cp bin Main
```

## 📖 Usage Guide

### Main Menu Options
1. **Manage Expenses** - Complete expense CRUD operations
2. **Manage Categories** - Category management and customization
3. **View Reports** - Detailed expense analysis and reporting
4. **Quick Stats** - Instant overview and recent activity
5. **Exit** - Safely close the application

### Adding an Expense
```
1. Choose "Manage Expenses" → "Add Expense"
2. Enter description: "Lunch at restaurant"
3. Enter amount: 25.50
4. Enter category: "Food"
5. Enter date: 2024-01-15 (or press Enter for today)
6. Enter payment method: "Credit Card"
```

### Default Categories
The application comes with 8 pre-defined categories:
- 🍕 Food
- 🚗 Transportation  
- 🎬 Entertainment
- 💡 Utilities
- 🏥 Healthcare
- 🛍️ Shopping
- 📚 Education
- 📦 Other

### Sample Data
On first run, the application automatically:
- Creates `data/` directory
- Initializes default categories
- Creates empty CSV files ready for your data

## 💾 Data Storage

### CSV File Format

**categories.csv:**
```csv
id,name,description
uuid1,Food,Groceries and dining out
uuid2,Transportation,Public transport, fuel, taxi
```

**expenses.csv:**
```csv
id,description,amount,category_id,date,payment_method
uuid1,Lunch at restaurant,25.50,uuid1,2024-01-15,Credit Card
```

### Data Persistence
- ✅ All data automatically saved to CSV files
- ✅ Data persists between application sessions
- ✅ Human-readable format for easy backup
- ✅ Compatible with spreadsheet software

### Backup & Restore
**To Backup:** Simply copy the `data/` folder  
**To Restore:** Replace the `data/` folder with your backup

## 🐛 Troubleshooting

### Common Issues & Solutions

**1. Compilation Errors:**
```bash
# Ensure you're in the ExpenseTracker directory
cd ExpenseTracker

# Check Java version
java -version

# If using packages, ensure directory structure matches package declarations
```

**2. File Permission Issues:**
```bash
# On Linux/Mac, ensure write permissions
chmod +w data/

# On Windows, run as administrator if needed
```

**3. Data Not Persisting:**
- Check if `data/` directory is created
- Verify CSV files exist in `data/` folder
- Ensure application has write permissions

**4. Corrupted CSV Files:**
- Delete corrupted CSV files
- Restart application (default categories will be recreated)
- Restore from backup if available

### Error Messages
- **"Category not found"** - Enter an existing category name
- **"Invalid date format"** - Use YYYY-MM-DD format (e.g., 2024-01-15)
- **"Cannot delete category"** - Category has existing expenses

## 🔧 Advanced Usage

### Custom Categories
Create custom categories for specific spending types:
- "Business Expenses"
- "Personal Care" 
- "Home Maintenance"
- "Travel & Vacation"

### Reporting Features
- **Monthly Trends** - Track spending patterns over time
- **Category Analysis** - Identify top spending areas
- **Payment Method Tracking** - Monitor cash vs card usage

## 📊 Sample Reports

### Category-wise Summary
```
Food: $450.00
Transportation: $200.00
Entertainment: $150.00
Utilities: $100.00
Grand Total: $900.00
```

### Quick Statistics
```
Total Expenses: $900.00
Current Month Expense: $300.00
Current Year Expense: $900.00

Top Spending Categories:
  Food: $450.00
  Transportation: $200.00
  Entertainment: $150.00

Recent Expenses:
  Groceries: $85.00 (2024-01-20)
  Movie Tickets: $25.00 (2024-01-18)
  Gas: $40.00 (2024-01-15)
```

## 🎯 Benefits

- ✅ **No Setup Required** - Runs with just Java
- ✅ **Portable** - Easy to move between computers
- ✅ **Data Control** - Your data stays in your files
- ✅ **Fast & Lightweight** - Quick startup and operation
- ✅ **Extensible** - Easy to add new features

## 🤝 Contributing

Feel free to extend this application with features like:
- Graphical User Interface (GUI)
- Data export to Excel/PDF
- Budget setting and alerts
- Recurring expense tracking
- Multi-currency support

## 📄 License

This project is open source and available under the MIT License.

---

**Happy Expense Tracking!** 💸📈

For any issues or questions, check the troubleshooting section or review the source code comments.