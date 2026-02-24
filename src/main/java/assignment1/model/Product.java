package assignment1.model;

/**
 * Product domain model.
 * Replaces Object[] with type-safe properties.
 */
public class Product {
    private final String id;
    private final String name;
    private final double price;
    private int stock;
    private final ProductCategory category;

    public Product(String id, String name, double price, int stock, ProductCategory category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public boolean isInStock() {
        return stock > 0;
    }

    @Override
    public String toString() {
        return String.format("Product{id='%s', name='%s', price=%.2f, stock=%d, category=%s}",
                id, name, price, stock, category);
    }
}
