package model;

/**
 * Product Class - Represents a single product in the inventory
 * Follows OOP Principle: ENCAPSULATION
 *
 * @author Inventory Team
 * @version 1.0
 */
public class Product {
    
    // ============ PRIVATE ATTRIBUTES (Encapsulation) ============
    private String productID;      // Unique identifier for each product
    private String name;           // Name of the product
    private int quantity;          // Current stock quantity
    private double price;          // Price per unit
    private String category;       // Product category
    
    
    // ============ CONSTRUCTOR (Default) ============
    /**
     * Default constructor - initializes product with null/0 values
     */
    public Product() {
        this.productID = "";
        this.name = "";
        this.quantity = 0;
        this.price = 0.0;
        this.category = "";
    }
    
    
    // ============ CONSTRUCTOR (Parameterized) ============
    /**
     * Parameterized constructor - initializes product with provided values
     * 
     * @param productID Unique product identifier
     * @param name      Name of the product
     * @param quantity  Stock quantity
     * @param price     Price per unit
     * @param category  Product category
     */
    public Product(String productID, String name, int quantity, 
                   double price, String category) {
        this.productID = productID;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.category = category;
    }
    
    
    // ============ GETTERS (Read Methods) ============
    /**
     * Returns the product ID
     * @return productID
     */
    public String getProductID() {
        return productID;
    }
    
    /**
     * Returns the product name
     * @return name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Returns the current quantity in stock
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }
    
    /**
     * Returns the price of the product
     * @return price
     */
    public double getPrice() {
        return price;
    }
    
    /**
     * Returns the product category
     * @return category
     */
    public String getCategory() {
        return category;
    }
    
    /**
     * Calculates and returns the total inventory value for this product
     * Formula: quantity × price
     * @return total value
     */
    public double getTotalValue() {
        return quantity * price;
    }
    
    
    // ============ SETTERS (Write Methods) ============
    /**
     * Sets the product ID
     * @param productID the ID to set
     */
    public void setProductID(String productID) {
        this.productID = productID;
    }
    
    /**
     * Sets the product name
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Sets the quantity in stock
     * @param quantity the quantity to set
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    /**
     * Sets the product price
     * @param price the price to set
     */
    public void setPrice(double price) {
        this.price = price;
    }
    
    /**
     * Sets the product category
     * @param category the category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }
    
    
    // ============ BUSINESS LOGIC METHODS ============
    /**
     * Checks if the product stock is low (less than 5 units)
     * Used for Stock Alert System
     * @return true if quantity < 5, false otherwise
     */
    public boolean isLowStock() {
        return quantity < 5;
    }
    
    /**
     * Increases the stock quantity by a certain amount
     * @param amount the amount to increase
     */
    public void increaseStock(int amount) {
        this.quantity += amount;
    }
    
    /**
     * Decreases the stock quantity by a certain amount
     * Prevents negative stock
     * @param amount the amount to decrease
     * @return true if successful, false if amount > current quantity
     */
    public boolean decreaseStock(int amount) {
        if (amount <= this.quantity) {
            this.quantity -= amount;
            return true;
        }
        return false;
    }
    
    
    // ============ toString() METHOD ============
    /**
     * Returns a string representation of the Product
     * Useful for debugging and displaying product info
     * @return formatted string with all product details
     */
    @Override
    public String toString() {
        return "Product{" +
                "ID='" + productID + '\'' +
                ", Name='" + name + '\'' +
                ", Quantity=" + quantity +
                ", Price=Rs. " + price +
                ", Category='" + category + '\'' +
                ", Total Value=Rs. " + getTotalValue() +
                '}';
    }
    
    
    // ============ equals() METHOD ============
    /**
     * Checks if two products are the same based on productID
     * @param obj the object to compare
     * @return true if product IDs match, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
    
        Product product = (Product) obj;
        return productID != null && productID.equals(product.productID);
    }
    
    // ============ hashCode() METHOD ============
    /**
     * Returns a hash code value for the object based on productID.
     * @return a hash code value for this object
     */
    @Override
    public int hashCode() {
        return productID != null ? productID.hashCode() : 0;
    }
}
