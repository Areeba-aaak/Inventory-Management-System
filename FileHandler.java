package utils;

import model.Product;
import service.Inventory;
import java.io.*;
import java.util.ArrayList;

/**
 * FileHandler Class - Manages file I/O operations
 * Handles saving and loading inventory from files
 * Follows OOP Principle: ENCAPSULATION
 * 
 * Supports CSV format for easy viewing and backup
 * 
 * @author Inventory Team
 * @version 1.0
 */
public class FileHandler {
    
    // ============ CONSTANTS ============
    private static final String FILE_PATH = "inventory_data.csv";
    private static final String DELIMITER = ",";
    private static final String HEADER = "ProductID,Name,Quantity,Price,Category";
    
    
    // ============ SAVE TO FILE ============
    /**
     * Saves inventory to CSV file
     * File format: ProductID, Name, Quantity, Price, Category
     * 
     * @param inventory the Inventory object to save
     * @return true if saved successfully, false if error occurs
     */
    public static boolean saveInventoryToFile(Inventory inventory) {
        try {
            // Create FileWriter with file path
            FileWriter fileWriter = new FileWriter(FILE_PATH);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            
            // Write header row
            bufferedWriter.write(HEADER);
            bufferedWriter.newLine();
            
            // Write each product as a new line
            ArrayList<Product> products = inventory.getAllProducts();
            for (Product product : products) {
                String line = formatProductToCSV(product);
                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }
            
            // Close the writer
            bufferedWriter.close();
            fileWriter.close();
            
            System.out.println("[SUCCESS] Inventory saved to " + FILE_PATH);
            return true;
            
        } catch (IOException e) {
            System.out.println("[ERROR] Error saving to file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Formats a Product object into CSV format
     * Format: ID,Name,Quantity,Price,Category
     * 
     * @param product the Product to format
     * @return formatted CSV string
     */
    private static String formatProductToCSV(Product product) {
        return product.getProductID() + DELIMITER +
               product.getName() + DELIMITER +
               product.getQuantity() + DELIMITER +
               product.getPrice() + DELIMITER +
               product.getCategory();
    }
    
    
    // ============ LOAD FROM FILE ============
    /**
     * Loads inventory from CSV file
     * Populates the Inventory object with saved products
     * 
     * @param inventory the Inventory object to populate
     * @return true if loaded successfully, false if file doesn't exist or error occurs
     */
    public static boolean loadInventoryFromFile(Inventory inventory) {
        File file = new File(FILE_PATH);
        
        // Check if file exists
        if (!file.exists()) {
            System.out.println("[INFO] No previous inventory found. Starting fresh.");
            return false;
        }
        
        try {
            // Create FileReader and BufferedReader
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            
            String line;
            boolean firstLine = true;
            
            // Read each line
            while ((line = bufferedReader.readLine()) != null) {
                // Skip header row
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                
                // Parse CSV line into Product object
                Product product = parseCSVToProduct(line);
                if (product != null) {
                    inventory.addProduct(product);
                }
            }
            
            // Close the reader
            bufferedReader.close();
            fileReader.close();
            
            System.out.println("[SUCCESS] Inventory loaded from " + FILE_PATH);
            return true;
            
        } catch (IOException e) {
            System.out.println("[ERROR] Error loading from file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Parses a CSV line into a Product object
     * Format: ID,Name,Quantity,Price,Category
     * 
     * @param csvLine the CSV line to parse
     * @return Product object or null if parsing fails
     */
    private static Product parseCSVToProduct(String csvLine) {
        try {
            String[] parts = csvLine.split(DELIMITER);
            
            // Check if all fields are present
            if (parts.length != 5) {
                System.out.println("[WARNING] Invalid CSV format: " + csvLine);
                return null;
            }
            
            // Extract and convert data
            String productID = parts[0].trim();
            String name = parts[1].trim();
            int quantity = Integer.parseInt(parts[2].trim());
            double price = Double.parseDouble(parts[3].trim());
            String category = parts[4].trim();
            
            // Create and return Product object
            return new Product(productID, name, quantity, price, category);
            
        } catch (NumberFormatException e) {
            System.out.println("[WARNING] Error parsing CSV line: " + csvLine);
            return null;
        }
    }
    
    
    // ============ BACKUP & EXPORT ============
    /**
     * Creates a backup of the inventory file
     * Backup file name: inventory_backup_TIMESTAMP.csv
     * 
     * @return true if backup created successfully
     */
    public static boolean createBackup() {
        try {
            File sourceFile = new File(FILE_PATH);
            
            if (!sourceFile.exists()) {
                System.out.println("[ERROR] No file to backup!");
                return false;
            }
            
            // Generate backup filename with timestamp
            String timestamp = System.currentTimeMillis() + "";
            String backupFile = "inventory_backup_" + timestamp + ".csv";
            
            // Copy file
            FileInputStream fis = new FileInputStream(sourceFile);
            FileOutputStream fos = new FileOutputStream(backupFile);
            
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, length);
            }
            
            fis.close();
            fos.close();
            
            System.out.println("[SUCCESS] Backup created: " + backupFile);
            return true;
            
        } catch (IOException e) {
            System.out.println("[ERROR] Error creating backup: " + e.getMessage());
            return false;
        }
    }
    
    
    // ============ FILE EXISTENCE CHECK ============
    /**
     * Checks if inventory file exists
     * 
     * @return true if file exists, false otherwise
     */
    public static boolean fileExists() {
        return new File(FILE_PATH).exists();
    }
    
    /**
     * Deletes the inventory file
     * Use with caution!
     * 
     * @return true if deleted successfully
     */
    public static boolean deleteFile() {
        File file = new File(FILE_PATH);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }
    
    /**
     * Gets the file path being used
     * 
     * @return FILE_PATH constant
     */
    public static String getFilePath() {
        return FILE_PATH;
    }
}
