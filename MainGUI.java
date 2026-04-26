package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Product;
import service.Inventory;
import utils.FileHandler;

/**
 * MainGUI Class - Main GUI for Inventory Management System
 * Uses Swing framework for user interface
 * Follows OOP Principles: ENCAPSULATION & ABSTRACTION
 * 
 * Features:
 * - Dashboard with statistics
 * - Add Product
 * - View Products Table
 * - Update/Delete Products
 * - Search functionality
 * - File persistence
 * - Stock alerts
 * 
 * @author Inventory Team
 * @version 1.0
 */
public class MainGUI extends JFrame implements ActionListener {
    
    // ============ GUI COMPONENTS ============
    private Inventory inventory;
    
    // Main containers
    private JPanel mainPanel;
    private JPanel centerPanel;
    private CardLayout cardLayout;
    private JPanel dashboardPanel;
    private JPanel addProductPanel;
    private JPanel viewProductsPanel;
    private JPanel updateProductPanel;
    
    // Dashboard components
    private JLabel totalProductsLabel;
    private JLabel totalQuantityLabel;
    private JLabel totalValueLabel;
    private JLabel lowStockLabel;
    
    // Add Product components
    private JTextField addProductIDField;
    private JTextField addProductNameField;
    private JTextField addProductQuantityField;
    private JTextField addProductPriceField;
    private JComboBox<String> addProductCategoryField;
    private JButton addProductButton;
    private JButton clearAddFormButton;
    
    // View Products components
    private JTable productsTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton;
    private JButton showAllButton;
    private JComboBox<String> categoryFilterCombo;
    private JButton filterButton;
    private JButton sortByPriceButton;
    private JButton sortByQuantityButton;
    private JButton sortByNameButton;
    private JButton deleteProductButton;
    private JButton refreshTableButton;
    
    // Update Product components
    private JTextField updateProductIDField;
    private JTextField updateProductNameField;
    private JTextField updateProductQuantityField;
    private JTextField updateProductPriceField;
    private JComboBox<String> updateProductCategoryField;
    private JButton searchUpdateButton;
    private JButton updateProductButton;
    private JButton clearUpdateFormButton;
    
    // Navigation buttons
    private JButton dashboardButton;
    private JButton addProductNavButton;
    private JButton viewProductsNavButton;
    private JButton updateProductNavButton;
    private JButton exitButton;
    
    // Menu bar
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenuItem saveMenuItem;
    private JMenuItem loadMenuItem;
    private JMenuItem backupMenuItem;
    private JMenuItem exitMenuItem;
    private JMenu helpMenu;
    private JMenuItem aboutMenuItem;
    
    
    // ============ CONSTRUCTOR ============
    /**
     * Initializes the GUI with Inventory object
     * 
     * @param inventory the Inventory object to manage
     */
    public MainGUI(Inventory inventory) {
        this.inventory = inventory;
        
        // Configure JFrame
        setTitle("📦 Inventory Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        setIconImage(new ImageIcon("icon.png").getImage());  // Optional icon
        
        // Initialize GUI
        initializeComponents();
        showDashboard();
    }

    public MainGUI() throws HeadlessException {
    }
    
    
    // ============ INITIALIZATION ============
    /**
     * Initializes all GUI components and layouts
     */
    private void initializeComponents() {
        // Create menu bar
        createMenuBar();
        
        // Create main panel with BorderLayout
        mainPanel = new JPanel(new BorderLayout());
        
        // Create navigation panel
        JPanel navPanel = createNavigationPanel();
        mainPanel.add(navPanel, BorderLayout.WEST);
        
        // Create content area with CardLayout
        cardLayout = new CardLayout();
        centerPanel = new JPanel(cardLayout);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Create dashboard panel
        dashboardPanel = createDashboardPanel();
        centerPanel.add(dashboardPanel, "Dashboard");
        
        // Create add product panel
        addProductPanel = createAddProductPanel();
        centerPanel.add(addProductPanel, "AddProduct");
        
        // Create view products panel
        viewProductsPanel = createViewProductsPanel();
        centerPanel.add(viewProductsPanel, "ViewProducts");
        
        // Create update product panel
        updateProductPanel = createUpdateProductPanel();
        centerPanel.add(updateProductPanel, "UpdateProduct");
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    
    // ============ CREATE MENU BAR ============
    /**
     * Creates the menu bar with File and Help menus
     */
    private void createMenuBar() {
        menuBar = new JMenuBar();
        
        // File Menu
        fileMenu = new JMenu("File");
        
        saveMenuItem = new JMenuItem("Save Inventory");
        saveMenuItem.addActionListener(this);
        fileMenu.add(saveMenuItem);
        
        loadMenuItem = new JMenuItem("Load Inventory");
        loadMenuItem.addActionListener(this);
        fileMenu.add(loadMenuItem);
        
        backupMenuItem = new JMenuItem("Create Backup");
        backupMenuItem.addActionListener(this);
        fileMenu.add(backupMenuItem);
        
        fileMenu.addSeparator();
        
        exitMenuItem = new JMenuItem("Exit");
        exitMenuItem.addActionListener(this);
        fileMenu.add(exitMenuItem);
        
        menuBar.add(fileMenu);
        
        // Help Menu
        helpMenu = new JMenu("Help");
        
        aboutMenuItem = new JMenuItem("About");
        aboutMenuItem.addActionListener(this);
        helpMenu.add(aboutMenuItem);
        
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    
    // ============ CREATE NAVIGATION PANEL ============
    /**
     * Creates the left navigation panel with buttons
     */
    private JPanel createNavigationPanel() {
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new GridLayout(5, 1, 10, 10));
        navPanel.setBackground(new Color(30, 30, 30));
        navPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        navPanel.setPreferredSize(new Dimension(150, 0));
        
        // Dashboard Button
        dashboardButton = createNavButton("Dashboard");
        dashboardButton.addActionListener(this);
        navPanel.add(dashboardButton);
        
        // Add Product Button
        addProductNavButton = createNavButton("Add Product");
        addProductNavButton.addActionListener(this);
        navPanel.add(addProductNavButton);
        
        // View Products Button
        viewProductsNavButton = createNavButton("View Products");
        viewProductsNavButton.addActionListener(this);
        navPanel.add(viewProductsNavButton);
        
        // Update Product Button
        updateProductNavButton = createNavButton("Update Product");
        updateProductNavButton.addActionListener(this);
        navPanel.add(updateProductNavButton);
        
        // Exit Button
        exitButton = createNavButton("Exit");
        exitButton.addActionListener(this);
        navPanel.add(exitButton);
        
        return navPanel;
    }
    
    /**
     * Helper method to create navigation buttons with consistent styling
     */
    private JButton createNavButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(41, 128, 185));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    
    // ============ CREATE DASHBOARD PANEL ============
    /**
     * Creates the dashboard panel with statistics
     */
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Title
        JLabel titleLabel = new JLabel("📊 DASHBOARD");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Statistics panel
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(2, 2, 20, 20));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        statsPanel.setBackground(new Color(240, 240, 240));
        
        // Total Products
        JPanel card1 = createStatCard("Total Products", "0");
        totalProductsLabel = (JLabel) card1.getComponent(1);
        statsPanel.add(card1);
        
        // Total Quantity
        JPanel card2 = createStatCard("Total Quantity", "0");
        totalQuantityLabel = (JLabel) card2.getComponent(1);
        statsPanel.add(card2);
        
        // Total Value
        JPanel card3 = createStatCard("Total Value", "Rs. 0.00");
        totalValueLabel = (JLabel) card3.getComponent(1);
        statsPanel.add(card3);
        
        // Low Stock Alert
        JPanel card4 = createStatCard("Low Stock Items", "0");
        lowStockLabel = (JLabel) card4.getComponent(1);
        statsPanel.add(card4);
        
        panel.add(statsPanel, BorderLayout.CENTER);
        
        // Update dashboard
        updateDashboard();
        
        return panel;
    }
    
    /**
     * Helper method to create stat cards
     */
    private JPanel createStatCard(String title, String value) {
        JPanel card = new JPanel();
        card.setLayout(new GridLayout(2, 1, 0, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(100, 150, 200), 2));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setHorizontalAlignment(JLabel.CENTER);
        valueLabel.setForeground(new Color(70, 130, 180));
        
        card.add(titleLabel);
        card.add(valueLabel);
        
        return card;
    }
    
    /**
     * Updates dashboard statistics
     */
    private void updateDashboard() {
        totalProductsLabel.setText(String.valueOf(inventory.getTotalProducts()));
        totalQuantityLabel.setText(String.valueOf(inventory.getTotalQuantity()));
        totalValueLabel.setText("Rs. " + String.format("%.2f", inventory.getTotalInventoryValue()));
        lowStockLabel.setText(String.valueOf(inventory.getLowStockCount()));
    }
    
    
    // ============ CREATE ADD PRODUCT PANEL ============
    /**
     * Creates the add product panel with form
     */
    private JPanel createAddProductPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Title
        JLabel titleLabel = new JLabel("➕ ADD NEW PRODUCT");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
        formPanel.setBackground(new Color(240, 240, 240));
        
        // Product ID
        formPanel.add(createLabel("Product ID:"));
        addProductIDField = new JTextField();
        addProductIDField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addProductIDField.setForeground(Color.BLACK);
        addProductIDField.setBackground(Color.WHITE);
        formPanel.add(addProductIDField);
        
        // Product Name
        formPanel.add(createLabel("Product Name:"));
        addProductNameField = new JTextField();
        addProductNameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addProductNameField.setForeground(Color.BLACK);
        addProductNameField.setBackground(Color.WHITE);
        formPanel.add(addProductNameField);
        
        // Quantity
        formPanel.add(createLabel("Quantity:"));
        addProductQuantityField = new JTextField();
        addProductQuantityField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addProductQuantityField.setForeground(Color.BLACK);
        addProductQuantityField.setBackground(Color.WHITE);
        formPanel.add(addProductQuantityField);
        
        // Price
        formPanel.add(createLabel("Price:"));
        addProductPriceField = new JTextField();
        addProductPriceField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addProductPriceField.setForeground(Color.BLACK);
        addProductPriceField.setBackground(Color.WHITE);
        formPanel.add(addProductPriceField);
        
        // Category
        formPanel.add(createLabel("Category:"));
        String[] defaultCategories = {"Electronics", "Furniture", "Stationery", "Clothing", "Food", "Other"};
        addProductCategoryField = new JComboBox<>(defaultCategories);
        addProductCategoryField.setEditable(true);
        addProductCategoryField.setSelectedIndex(-1);
        addProductCategoryField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addProductCategoryField.setForeground(Color.BLACK);
        addProductCategoryField.setBackground(Color.WHITE);
                JPanel categoryPanel = new JPanel(new BorderLayout(5, 0));
        categoryPanel.setBackground(new Color(240, 240, 240));
        categoryPanel.add(addProductCategoryField, BorderLayout.CENTER);
        JButton addCatBtn = new JButton("+");
        addCatBtn.setToolTipText("Add Custom Category");
        addCatBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addCatBtn.setBackground(new Color(41, 128, 185));
        addCatBtn.setForeground(Color.WHITE);
        addCatBtn.setFocusPainted(false);
        addCatBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addCatBtn.addActionListener(e -> {
            String newCat = JOptionPane.showInputDialog(this, "Enter new custom category:", "New Category", JOptionPane.PLAIN_MESSAGE);
            if (newCat != null && !newCat.trim().isEmpty()) {
                boolean exists = false;
                for (int i = 0; i < addProductCategoryField.getItemCount(); i++) {
                    if (addProductCategoryField.getItemAt(i).equalsIgnoreCase(newCat.trim())) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    addProductCategoryField.addItem(newCat.trim());
                }
                addProductCategoryField.setSelectedItem(newCat.trim());
            }
        });
        categoryPanel.add(addCatBtn, BorderLayout.EAST);
        formPanel.add(categoryPanel);
        
        // Buttons
        addProductButton = createActionButton("Add Product");
        addProductButton.addActionListener(this);
        
        clearAddFormButton = createActionButton("Clear Form");
        clearAddFormButton.addActionListener(this);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.add(addProductButton);
        buttonPanel.add(clearAddFormButton);
        
        formPanel.add(buttonPanel);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Helper method to create labels
     */
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return label;
    }
    
    /**
     * Helper method to create action buttons
     */
    private JButton createActionButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(46, 204, 113));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    
    // ============ CREATE VIEW PRODUCTS PANEL ============
    /**
     * Creates the view products panel with table and search
     */
    private JPanel createViewProductsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Title
        JLabel titleLabel = new JLabel("📋 VIEW PRODUCTS");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Search and filter panel
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controlPanel.setBackground(new Color(200, 220, 240));
        
        // Search
        controlPanel.add(new JLabel("Search:"));
        searchField = new JTextField(15);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        controlPanel.add(searchField);
        
        searchButton = createActionButton("Search");
        searchButton.addActionListener(this);
        controlPanel.add(searchButton);
        
        showAllButton = createActionButton("Show All");
        showAllButton.addActionListener(this);
        controlPanel.add(showAllButton);
        
        // Category filter
        controlPanel.add(new JLabel("Filter by Category:"));
        categoryFilterCombo = new JComboBox<>();
        categoryFilterCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        controlPanel.add(categoryFilterCombo);
        
        filterButton = createActionButton("Filter");
        filterButton.addActionListener(this);
        controlPanel.add(filterButton);
        
        // Sorting buttons
        sortByNameButton = createActionButton("Sort by Name");
        sortByNameButton.addActionListener(this);
        controlPanel.add(sortByNameButton);
        
        sortByPriceButton = createActionButton("Sort by Price");
        sortByPriceButton.addActionListener(this);
        controlPanel.add(sortByPriceButton);
        
        sortByQuantityButton = createActionButton("Sort by Qty");
        sortByQuantityButton.addActionListener(this);
        controlPanel.add(sortByQuantityButton);
        
        refreshTableButton = createActionButton("Refresh");
        refreshTableButton.addActionListener(this);
        controlPanel.add(refreshTableButton);
        
        deleteProductButton = createActionButton("Delete Selected");
        deleteProductButton.setBackground(new Color(231, 76, 60));
        deleteProductButton.addActionListener(this);
        controlPanel.add(deleteProductButton);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        
        // Table
        String[] columnNames = {"Product ID", "Name", "Quantity", "Price", "Category", "Total Value"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // Make table read-only
            }
        };
        
        productsTable = new JTable(tableModel);
        productsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        productsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(productsTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Load initial data
        refreshProductsTable(inventory.getAllProducts());
        updateCategoryFilter();
        updateCategoryDropdowns();
        
        return panel;
    }
    
    /**
     * Refreshes the products table with given products
     */
    private void refreshProductsTable(ArrayList<Product> products) {
        tableModel.setRowCount(0);  // Clear table
        
        for (Product product : products) {
            Object[] row = {
                product.getProductID(),
                product.getName(),
                product.getQuantity(),
                "Rs. " + String.format("%.2f", product.getPrice()),
                product.getCategory(),
                "Rs. " + String.format("%.2f", product.getTotalValue())
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Updates category filter dropdown
     */
    private void updateCategoryFilter() {
        categoryFilterCombo.removeAllItems();
        categoryFilterCombo.addItem("All Categories");
        
        ArrayList<String> categories = inventory.getAllCategories();
        for (String category : categories) {
            categoryFilterCombo.addItem(category);
        }
    }
    
    
    // ============ CREATE UPDATE PRODUCT PANEL ============
    /**
     * Creates the update product panel
     */
    private JPanel createUpdateProductPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Title
        JLabel titleLabel = new JLabel("✏️ UPDATE PRODUCT");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(7, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
        formPanel.setBackground(new Color(240, 240, 240));
        
        // Search by ID
        formPanel.add(createLabel("Product ID (to search):"));
        updateProductIDField = new JTextField();
        updateProductIDField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        updateProductIDField.setForeground(Color.BLACK);
        updateProductIDField.setBackground(Color.WHITE);
        formPanel.add(updateProductIDField);
        
        // Search button
        searchUpdateButton = createActionButton("Search");
        searchUpdateButton.addActionListener(this);
        JPanel searchPanel = new JPanel();
        searchPanel.setBackground(new Color(240, 240, 240));
        searchPanel.add(searchUpdateButton);
        formPanel.add(new JLabel(""));
        formPanel.add(searchPanel);
        
        // Product Name
        formPanel.add(createLabel("Product Name:"));
        updateProductNameField = new JTextField();
        updateProductNameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        updateProductNameField.setForeground(Color.BLACK);
        updateProductNameField.setBackground(Color.WHITE);
        formPanel.add(updateProductNameField);
        
        // Quantity
        formPanel.add(createLabel("Quantity:"));
        updateProductQuantityField = new JTextField();
        updateProductQuantityField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        updateProductQuantityField.setForeground(Color.BLACK);
        updateProductQuantityField.setBackground(Color.WHITE);
        formPanel.add(updateProductQuantityField);
        
        // Price
        formPanel.add(createLabel("Price:"));
        updateProductPriceField = new JTextField();
        updateProductPriceField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        updateProductPriceField.setForeground(Color.BLACK);
        updateProductPriceField.setBackground(Color.WHITE);
        formPanel.add(updateProductPriceField);
        
        // Category
        formPanel.add(createLabel("Category:"));
        String[] defaultCategoriesUpdate = {"Electronics", "Furniture", "Stationery", "Clothing", "Food", "Other"};
        updateProductCategoryField = new JComboBox<>(defaultCategoriesUpdate);
        updateProductCategoryField.setEditable(true);
        updateProductCategoryField.setSelectedIndex(-1);
        updateProductCategoryField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        updateProductCategoryField.setForeground(Color.BLACK);
        updateProductCategoryField.setBackground(Color.WHITE);
                JPanel updateCategoryPanel = new JPanel(new BorderLayout(5, 0));
        updateCategoryPanel.setBackground(new Color(240, 240, 240));
        updateCategoryPanel.add(updateProductCategoryField, BorderLayout.CENTER);
        JButton updateCatBtn = new JButton("+");
        updateCatBtn.setToolTipText("Add Custom Category");
        updateCatBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        updateCatBtn.setBackground(new Color(41, 128, 185));
        updateCatBtn.setForeground(Color.WHITE);
        updateCatBtn.setFocusPainted(false);
        updateCatBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        updateCatBtn.addActionListener(e -> {
            String newCat = JOptionPane.showInputDialog(this, "Enter new custom category:", "New Category", JOptionPane.PLAIN_MESSAGE);
            if (newCat != null && !newCat.trim().isEmpty()) {
                boolean exists = false;
                for (int i = 0; i < updateProductCategoryField.getItemCount(); i++) {
                    if (updateProductCategoryField.getItemAt(i).equalsIgnoreCase(newCat.trim())) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    updateProductCategoryField.addItem(newCat.trim());
                }
                updateProductCategoryField.setSelectedItem(newCat.trim());
            }
        });
        updateCategoryPanel.add(updateCatBtn, BorderLayout.EAST);
        formPanel.add(updateCategoryPanel);
        
        // Update and Clear buttons
        updateProductButton = createActionButton("Update Product");
        updateProductButton.addActionListener(this);
        
        clearUpdateFormButton = createActionButton("Clear Form");
        clearUpdateFormButton.addActionListener(this);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.add(updateProductButton);
        buttonPanel.add(clearUpdateFormButton);
        
        formPanel.add(buttonPanel);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    
    // ============ NAVIGATION METHODS ============
    /**
     * Shows the dashboard panel
     */
    private void showDashboard() {
        updateDashboard();
        cardLayout.show(centerPanel, "Dashboard");
    }
    
    /**
     * Shows the add product panel
     */
    private void showAddProduct() {
        clearAddProductForm();
        cardLayout.show(centerPanel, "AddProduct");
    }
    
    /**
     * Shows the view products panel
     */
    private void showViewProducts() {
        refreshProductsTable(inventory.getAllProducts());
        updateCategoryFilter();
        updateCategoryDropdowns();
        cardLayout.show(centerPanel, "ViewProducts");
    }
    
    /**
     * Shows the update product panel
     */
    private void showUpdateProduct() {
        clearUpdateProductForm();
        cardLayout.show(centerPanel, "UpdateProduct");
    }
    
    
    /**
     * Updates category dropdowns with all unique categories
     */
    private void updateCategoryDropdowns() {
        if (addProductCategoryField == null || updateProductCategoryField == null) return;
        
        java.util.ArrayList<String> existing = inventory.getAllCategories();
        String[] defaults = {"Electronics", "Furniture", "Stationery", "Clothing", "Food", "Other"};
        
        java.util.LinkedHashSet<String> allCats = new java.util.LinkedHashSet<>();
        for (String d : defaults) allCats.add(d);
        allCats.addAll(existing);
        
        Object addSel = addProductCategoryField.getSelectedItem();
        Object upSel = updateProductCategoryField.getSelectedItem();
        
        addProductCategoryField.removeAllItems();
        updateProductCategoryField.removeAllItems();
        
        for (String c : allCats) {
            addProductCategoryField.addItem(c);
            updateProductCategoryField.addItem(c);
        }
        
        if (addSel != null) addProductCategoryField.setSelectedItem(addSel);
        else addProductCategoryField.setSelectedIndex(-1);
        
        if (upSel != null) updateProductCategoryField.setSelectedItem(upSel);
        else updateProductCategoryField.setSelectedIndex(-1);
    }

    // ============ ACTION METHODS ============
    /**
     * Handles add product button click
     */
    private void handleAddProduct() {
        try {
            String productID = addProductIDField.getText().trim();
            String name = addProductNameField.getText().trim();
            int quantity = Integer.parseInt(addProductQuantityField.getText().trim());
            double price = Double.parseDouble(addProductPriceField.getText().trim());
            String category = addProductCategoryField.getSelectedItem() != null ? addProductCategoryField.getSelectedItem().toString().trim() : "";
            
            // Validation
            if (productID.isEmpty() || name.isEmpty() || category.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (quantity < 0 || price < 0) {
                JOptionPane.showMessageDialog(this, "Quantity and Price must be positive!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Create and add product
            Product product = new Product(productID, name, quantity, price, category);
            if (inventory.addProduct(product)) {
                JOptionPane.showMessageDialog(this, "✅ Product added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearAddProductForm();
                updateDashboard();
                updateCategoryDropdowns();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Product ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Please enter valid numbers for Quantity and Price!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Handles update product button click
     */
    private void handleUpdateProduct() {
        try {
            String productID = updateProductIDField.getText().trim();
            String name = updateProductNameField.getText().trim();
            int quantity = Integer.parseInt(updateProductQuantityField.getText().trim());
            double price = Double.parseDouble(updateProductPriceField.getText().trim());
            String category = updateProductCategoryField.getSelectedItem() != null ? updateProductCategoryField.getSelectedItem().toString().trim() : "";
            
            if (productID.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Product ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Product updatedProduct = new Product(productID, name, quantity, price, category);
            if (inventory.updateProduct(productID, updatedProduct)) {
                JOptionPane.showMessageDialog(this, "✅ Product updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearUpdateProductForm();
                updateDashboard();
                updateCategoryDropdowns();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Product not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "❌ Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Handles search update button click
     */
    private void handleSearchUpdate() {
        String productID = updateProductIDField.getText().trim();
        if (productID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Product ID!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Product product = inventory.searchProductByID(productID);
        if (product != null) {
            updateProductNameField.setText(product.getName());
            updateProductQuantityField.setText(String.valueOf(product.getQuantity()));
            updateProductPriceField.setText(String.valueOf(product.getPrice()));
            updateProductCategoryField.setSelectedItem(product.getCategory());
        } else {
            JOptionPane.showMessageDialog(this, "❌ Product not found!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Handles delete product button click
     */
    private void handleDeleteProduct() {
        int selectedRow = productsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String productID = (String) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this product?", "Confirm", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (inventory.removeProduct(productID)) {
                JOptionPane.showMessageDialog(this, "✅ Product deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshProductsTable(inventory.getAllProducts());
                updateDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error deleting product!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Handles search button click
     */
    private void handleSearch() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            refreshProductsTable(inventory.getAllProducts());
            return;
        }
        
        ArrayList<Product> results = inventory.searchProductByName(searchTerm);
        refreshProductsTable(results);
    }
    
    /**
     * Handles filter button click
     */
    private void handleFilter() {
        String selectedCategory = (String) categoryFilterCombo.getSelectedItem();
        
        if (selectedCategory.equals("All Categories")) {
            refreshProductsTable(inventory.getAllProducts());
        } else {
            ArrayList<Product> results = inventory.searchProductByCategory(selectedCategory);
            refreshProductsTable(results);
        }
    }
    
    /**
     * Clear add product form
     */
    private void clearAddProductForm() {
        addProductIDField.setText("");
        addProductNameField.setText("");
        addProductQuantityField.setText("");
        addProductPriceField.setText("");
        addProductCategoryField.setSelectedIndex(-1);
    }
    
    /**
     * Clear update product form
     */
    private void clearUpdateProductForm() {
        updateProductIDField.setText("");
        updateProductNameField.setText("");
        updateProductQuantityField.setText("");
        updateProductPriceField.setText("");
        updateProductCategoryField.setSelectedIndex(-1);
    }
    
    
    // ============ MENU ACTION HANDLERS ============
    /**
     * Handles menu item actions
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Navigation buttons
        if (e.getSource() == dashboardButton) {
            showDashboard();
        } else if (e.getSource() == addProductNavButton) {
            showAddProduct();
        } else if (e.getSource() == viewProductsNavButton) {
            showViewProducts();
        } else if (e.getSource() == updateProductNavButton) {
            showUpdateProduct();
        } else if (e.getSource() == exitButton) {
            handleExit();
        }
        
        // Add Product Panel
        else if (e.getSource() == addProductButton) {
            handleAddProduct();
        } else if (e.getSource() == clearAddFormButton) {
            clearAddProductForm();
        }
        
        // View Products Panel
        else if (e.getSource() == searchButton) {
            handleSearch();
        } else if (e.getSource() == showAllButton) {
            searchField.setText("");
            refreshProductsTable(inventory.getAllProducts());
        } else if (e.getSource() == filterButton) {
            handleFilter();
        } else if (e.getSource() == sortByNameButton) {
            refreshProductsTable(inventory.sortByName());
        } else if (e.getSource() == sortByPriceButton) {
            refreshProductsTable(inventory.sortByPrice());
        } else if (e.getSource() == sortByQuantityButton) {
            refreshProductsTable(inventory.sortByQuantity());
        } else if (e.getSource() == deleteProductButton) {
            handleDeleteProduct();
        } else if (e.getSource() == refreshTableButton) {
            refreshProductsTable(inventory.getAllProducts());
            updateCategoryFilter();
        }
        
        // Update Product Panel
        else if (e.getSource() == searchUpdateButton) {
            handleSearchUpdate();
        } else if (e.getSource() == updateProductButton) {
            handleUpdateProduct();
        } else if (e.getSource() == clearUpdateFormButton) {
            clearUpdateProductForm();
        }
        
        // Menu items
        else if (e.getSource() == saveMenuItem) {
            handleSave();
        } else if (e.getSource() == loadMenuItem) {
            handleLoad();
        } else if (e.getSource() == backupMenuItem) {
            handleBackup();
        } else if (e.getSource() == exitMenuItem) {
            handleExit();
        } else if (e.getSource() == aboutMenuItem) {
            handleAbout();
        }
    }
    
    /**
     * Handles save menu action
     */
    private void handleSave() {
        if (FileHandler.saveInventoryToFile(inventory)) {
            JOptionPane.showMessageDialog(this, "✅ Inventory saved to file!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "❌ Error saving file!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Handles load menu action
     */
    private void handleLoad() {
        inventory.clearInventory();  // Clear current inventory
        if (FileHandler.loadInventoryFromFile(inventory)) {
            JOptionPane.showMessageDialog(this, "✅ Inventory loaded from file!", "Success", JOptionPane.INFORMATION_MESSAGE);
            updateDashboard();
            refreshProductsTable(inventory.getAllProducts());
            updateCategoryFilter();
            updateCategoryDropdowns();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Error loading file!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Handles backup menu action
     */
    private void handleBackup() {
        if (FileHandler.createBackup()) {
            JOptionPane.showMessageDialog(this, "✅ Backup created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "❌ Error creating backup!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Handles exit
     */
    private void handleExit() {
        int confirm = JOptionPane.showConfirmDialog(this, "Do you want to save before exiting?", "Confirm", JOptionPane.YES_NO_CANCEL_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            FileHandler.saveInventoryToFile(inventory);
        }
        System.exit(0);
    }
    
    /**
     * Handles about menu action
     */
    private void handleAbout() {
        JOptionPane.showMessageDialog(this, 
            "📦 Inventory Management System v1.0\n\n" +
            "A comprehensive solution for managing inventory\n" +
            "using Java and Swing\n\n" +
            "© 2024 Inventory Team\n" +
            "University Project",
            "About", JOptionPane.INFORMATION_MESSAGE);
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
}
