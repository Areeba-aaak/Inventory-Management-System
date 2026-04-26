import model.Product;
import service.Inventory;
import ui.MainGUI;
import utils.FileHandler;
import javax.swing.SwingUtilities;

/**
 * Main Class - Entry point for Inventory Management System
 */
public class Main {

    public static void main(String[] args) {

        // Create Inventory object
        Inventory inventory = new Inventory();

        // ================= FILE LOADING =================
        try {
            if (FileHandler.fileExists()) {
                FileHandler.loadInventoryFromFile(inventory);
                System.out.println("[SUCCESS] Existing inventory loaded successfully!");
            } else {
                System.out.println("[INFO] No previous data found. Adding sample products...");
                addSampleData(inventory);
            }
        } catch (Exception e) {
            System.out.println("[WARNING] Error loading file. Using sample data.");
            addSampleData(inventory);
        }

        // ================= SUMMARY =================
        System.out.println("\n📊 INVENTORY SUMMARY:");
        System.out.println("Total Products: " + inventory.getTotalProducts());
        System.out.println("Total Quantity: " + inventory.getTotalQuantity());
        System.out.println("Total Value: Rs. " + String.format("%.2f", inventory.getTotalInventoryValue()));

        // ================= LOW STOCK CHECK =================
        if (inventory.hasLowStock()) {
            System.out.println("\n[WARNING] " + inventory.getLowStockCount() + " products have low stock!");
            inventory.displayLowStockAlert();
        }

        // ================= DISPLAY (CONSOLE MODE) =================
        inventory.displayAllProducts();

        // ================= GUI LAUNCH =================
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("[WARNING] Could not set Nimbus Look and Feel.");
        }
        
        try {
            SwingUtilities.invokeLater(() -> {
                MainGUI gui = new MainGUI(inventory);
                gui.setVisible(true);
            });
            System.out.println("[INFO] GUI successfully started.");
        } catch (Exception e) {
            System.out.println("[ERROR] GUI failed to start.");
        }

        System.out.println("\n[SUCCESS] Program executed successfully!");
    }

    /**
     * Adds sample data to inventory
     */
    private static void addSampleData(Inventory inventory) {

        inventory.addProduct(new Product("P001", "Laptop", 5, 50000, "Electronics"));
        inventory.addProduct(new Product("P002", "Mouse", 2, 500, "Electronics"));
        inventory.addProduct(new Product("P003", "Keyboard", 8, 2000, "Electronics"));
        inventory.addProduct(new Product("P004", "Monitor", 3, 15000, "Electronics"));
        inventory.addProduct(new Product("P005", "Desk", 10, 8000, "Furniture"));
        inventory.addProduct(new Product("P006", "Chair", 15, 5000, "Furniture"));
        inventory.addProduct(new Product("P007", "Notebook", 50, 100, "Stationery"));
        inventory.addProduct(new Product("P008", "Pen", 200, 10, "Stationery"));
        inventory.addProduct(new Product("P009", "Folder", 75, 50, "Stationery"));
        inventory.addProduct(new Product("P010", "Headphones", 4, 3000, "Electronics"));

        System.out.println("[SUCCESS] " + inventory.getTotalProducts() + " sample products added!");
    }
}