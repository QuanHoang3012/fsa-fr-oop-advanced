package assignment1.model;

/**
 * OrderItem domain model.
 * Represents a single line item in an order.
 */
public class OrderItem {
    private final String productId;
    private final String productName;
    private final double price;
    private final int quantity;

    public OrderItem(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return String.format("OrderItem{productId='%s', name='%s', price=%.2f, qty=%d}",
                productId, productName, price, quantity);
    }
}
