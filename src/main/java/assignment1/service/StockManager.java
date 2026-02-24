package assignment1.service;

import assignment1.model.Product;
import assignment1.model.ProductCategory;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing product stock.
 * Single Responsibility - only handles inventory operations.
 */
public class StockManager {
    
    private final Map<String, Product> products;

    public StockManager() {
        this.products = new HashMap<>();
        initializeSampleProducts();
    }

    private void initializeSampleProducts() {
        addProduct(new Product("P001", "Laptop", 999.99, 50, ProductCategory.ELECTRONICS));
        addProduct(new Product("P002", "T-Shirt", 29.99, 200, ProductCategory.CLOTHING));
        addProduct(new Product("P003", "Coffee Beans", 15.99, 100, ProductCategory.FOOD));
        addProduct(new Product("P004", "Headphones", 149.99, 75, ProductCategory.ELECTRONICS));
    }

    /**
     * Adds a product to the inventory.
     * 
     * @param product the product to add
     */
    public void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    /**
     * Finds a product by ID.
     * 
     * @param productId the product ID
     * @return Optional containing the product if found
     */
    public Optional<Product> findProduct(String productId) {
        return Optional.ofNullable(products.get(productId));
    }

    /**
     * Checks if a product is in stock.
     * 
     * @param productId the product ID
     * @return true if the product is in stock
     */
    public boolean isInStock(String productId) {
        return findProduct(productId)
                .map(Product::isInStock)
                .orElse(false);
    }

    /**
     * Reserves stock for a product (decrements by 1).
     * 
     * @param productId the product ID
     * @return true if stock was successfully reserved
     */
    public boolean reserveStock(String productId) {
        return findProduct(productId)
                .filter(Product::isInStock)
                .map(product -> {
                    product.setStock(product.getStock() - 1);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Releases reserved stock (increments by 1).
     * 
     * @param productId the product ID
     */
    public void releaseStock(String productId) {
        findProduct(productId).ifPresent(product -> 
                product.setStock(product.getStock() + 1));
    }

    /**
     * Gets the current stock level for a product.
     * 
     * @param productId the product ID
     * @return the stock level, or 0 if product not found
     */
    public int getStockLevel(String productId) {
        return findProduct(productId)
                .map(Product::getStock)
                .orElse(0);
    }
}
