package assignment1.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Order domain model.
 * Replaces Object[] with type-safe order representation.
 */
public class Order {
    private final String orderId;
    private final String customerId;
    private final String customerEmail;
    private final List<OrderItem> items;
    private final double total;
    private OrderStatus status;
    private final String shippingAddress;
    private String trackingNumber;

    public Order(String orderId, String customerId, String customerEmail,
                 List<OrderItem> items, double total, String shippingAddress) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerEmail = customerEmail;
        this.items = new ArrayList<>(items);
        this.total = total;
        this.status = OrderStatus.CONFIRMED;
        this.shippingAddress = shippingAddress;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getTotal() {
        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    @Override
    public String toString() {
        return String.format("Order{id='%s', customer='%s', status=%s, total=%.2f}",
                orderId, customerId, status, total);
    }
}
