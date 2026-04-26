package service;

import java.util.ArrayList;
import model.Product;

/**
 * Inventory Class - Manages all products
 * Follows OOP Principle: ABSTRACTION & ENCAPSULATION
 * 
 * Acts as a MANAGER/CONTROLLER for Product objects
 * Provides CRUD operations: Create, Read, Update, Delete
 * 
 * @author Inventory Team
 * @version 1.0
 */
public class Inventory {
    
    // ============ PRIVATE ATTRIBUTES ============
    private ArrayList<Product> products;  // List to store all products
    
    
    // ============ CONSTRUCTOR ============
    /**
     * Constructor - initializes empty inventory
     */
    public Inventory() {
        this.products = new ArrayList<>();
    }
    
    
    // ============ CREATE OPERATION ============
    /**
     * Adds a new product to inventory
     * Prevents duplicate product IDs
     * 
     * @param product the product to add
     * @return true if added successfully, false if ID already exists
     */
    public boolean addProduct(Product product) {
        // Check if product with same ID already exists
        for (Product p : products) {
            if (p.getProductID().equals(product.getProductID())) {
                return false;  // Duplicate ID not allowed
            }
        }
        products.add(product);  // Add new product
        return true;
    }
    
    
    // ============ READ OPERATIONS ============
    /**
     * Retrieves a product by its ID
     * 
     * @param productID the ID to search for
     * @return the Product object if found, null otherwise
     */
    public Product searchProductByID(String productID) {
        for (Product product : products) {
            if (product.getProductID().equals(productID)) {
                return product;  // Found the product
            }
        }
        return null;  // Product not found
    }
    
    /**
     * Searches products by name (partial match)
     * Example: searching "lap" returns "Laptop"
     * 
     * @param name the name to search for
     * @return ArrayList of matching products
     */
    public ArrayList<Product> searchProductByName(String name) {
        ArrayList<Product> results = new ArrayList<>();
        String searchTerm = name.toLowerCase();  // Case-insensitive search
        
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(searchTerm)) {
                results.add(product);
            }
        }
        return results;
    }
    
    /**
     * Gets all products in a specific category
     * 
     * @param category the category to filter by
     * @return ArrayList of products in that category
     */
    public ArrayList<Product> searchProductByCategory(String category) {
        ArrayList<Product> results = new ArrayList<>();
        
        for (Product product : products) {
            if (product.getCategory().equalsIgnoreCase(category)) {
                results.add(product);
            }
        }
        return results;
    }
    
    /**
     * Gets all products in inventory
     * 
     * @return ArrayList of all products
     */
    public ArrayList<Product> getAllProducts() {
        return products;
    }
    
    /**
     * Gets total number of products
     * 
     * @return size of product list
     */
    public int getTotalProducts() {
        return products.size();
    }
    
    /**
     * Gets total inventory value
     * Calculated by summing (quantity × price) for all products
     * 
     * @return total value
     */
    public double getTotalInventoryValue() {
        double totalValue = 0;
        for (Product product : products) {
            totalValue += product.getTotalValue();
        }
        return totalValue;
    }
    
    /**
     * Gets total quantity of all products combined
     * 
     * @return total quantity
     */
    public int getTotalQuantity() {
        int total = 0;
        for (Product product : products) {
            total += product.getQuantity();
        }
        return total;
    }
    
    
    // ============ UPDATE OPERATION ============
    /**
     * Updates an existing product
     * 
     * @param productID the ID of product to update
     * @param updatedProduct the updated product object
     * @return true if updated successfully, false if product not found
     */
    public boolean updateProduct(String productID, Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductID().equals(productID)) {
                // Update all fields
                Product p = products.get(i);
                p.setName(updatedProduct.getName());
                p.setQuantity(updatedProduct.getQuantity());
                p.setPrice(updatedProduct.getPrice());
                p.setCategory(updatedProduct.getCategory());
                return true;  // Update successful
            }
        }
        return false;  // Product not found
    }
    
    /**
     * Updates only the quantity of a product
     * 
     * @param productID the ID of product to update
     * @param newQuantity the new quantity value
     * @return true if updated successfully, false if product not found
     */
    public boolean updateQuantity(String productID, int newQuantity) {
        Product product = searchProductByID(productID);
        if (product != null) {
            product.setQuantity(newQuantity);
            return true;
        }
        return false;
    }
    
    /**
     * Updates only the price of a product
     * 
     * @param productID the ID of product to update
     * @param newPrice the new price value
     * @return true if updated successfully, false if product not found
     */
    public boolean updatePrice(String productID, double newPrice) {
        Product product = searchProductByID(productID);
        if (product != null) {
            product.setPrice(newPrice);
            return true;
        }
        return false;
    }
    
    
    // ============ DELETE OPERATION ============
    /**
     * Removes a product from inventory by ID
     * 
     * @param productID the ID of product to remove
     * @return true if removed successfully, false if product not found
     */
    public boolean removeProduct(String productID) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductID().equals(productID)) {
                products.remove(i);  // Remove from list
                return true;  // Removal successful
            }
        }
        return false;  // Product not found
    }
    
    /**
     * Clears entire inventory (removes all products)
     * Used with caution!
     */
    public void clearInventory() {
        products.clear();
    }
    
    
    // ============ STOCK ALERT SYSTEM ============
    /**
     * Gets all products with low stock (quantity < 5)
     * Critical for stock management and alerts
     * 
     * @return ArrayList of products with low stock
     */
    public ArrayList<Product> getLowStockProducts() {
        ArrayList<Product> lowStockProducts = new ArrayList<>();
        
        for (Product product : products) {
            if (product.isLowStock()) {  // Calls isLowStock() from Product class
                lowStockProducts.add(product);
            }
        }
        return lowStockProducts;
    }
    
    /**
     * Counts how many products have low stock
     * 
     * @return count of low stock products
     */
    public int getLowStockCount() {
        return getLowStockProducts().size();
    }
    
    /**
     * Checks if any product has low stock
     * 
     * @return true if at least one product has low stock
     */
    public boolean hasLowStock() {
        return getLowStockCount() > 0;
    }
    
    
    // ============ FILTERING & SORTING ============
    /**
     * Gets all unique categories in inventory
     * 
     * @return ArrayList of category names
     */
    public ArrayList<String> getAllCategories() {
        ArrayList<String> categories = new ArrayList<>();
        
        for (Product product : products) {
            String category = product.getCategory();
            if (!categories.contains(category)) {
                categories.add(category);
            }
        }
        return categories;
    }
    
    /**
     * Sorts products by price (ascending)
     * 
     * @return sorted ArrayList of products
     */
    public ArrayList<Product> sortByPrice() {
        ArrayList<Product> sorted = new ArrayList<>(products);
        sorted.sort(java.util.Comparator.comparing(Product::getPrice));
        return sorted;
    }
    
    /**
     * Sorts products by quantity (ascending)
     * 
     * @return sorted ArrayList of products
     */
    public ArrayList<Product> sortByQuantity() {
        ArrayList<Product> sorted = new ArrayList<>(products);
        sorted.sort(java.util.Comparator.comparing(Product::getQuantity));
        return sorted;
    }
    
    /**
     * Sorts products by name (alphabetically)
     * 
     * @return sorted ArrayList of products
     */
    public ArrayList<Product> sortByName() {
        ArrayList<Product> sorted = new ArrayList<>(products);
        sorted.sort(java.util.Comparator.comparing(Product::getName));
        return sorted;
    }
    
    
    // ============ DISPLAY METHODS ============
    /**
     * Displays all products in inventory
     * Useful for console output
     */
    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("\n[ERROR] Inventory is empty!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(100));
        System.out.println("COMPLETE INVENTORY");
        System.out.println("=".repeat(100));
        
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i).toString());
        }
        
        System.out.println("=".repeat(100));
        System.out.println("Total Products: " + getTotalProducts());
        System.out.println("Total Quantity: " + getTotalQuantity());
        System.out.println("Total Value: Rs. " + String.format("%.2f", getTotalInventoryValue()));
        System.out.println("=".repeat(100) + "\n");
    }
    
    /**
     * Displays low stock alert
     */
    public void displayLowStockAlert() {
        ArrayList<Product> lowStock = getLowStockProducts();
        
        if (lowStock.isEmpty()) {
            System.out.println("\n[SUCCESS] All products have sufficient stock!");
            return;
        }
        
        System.out.println("\n" + "! ".repeat(40));
        System.out.println("LOW STOCK ALERT!");
        System.out.println("! ".repeat(40));
        
        for (Product product : lowStock) {
            System.out.println("[ALERT] " + product.getName() + " - Quantity: " + product.getQuantity());
        }
        
        System.out.println("! ".repeat(40) + "\n");
    }
}
