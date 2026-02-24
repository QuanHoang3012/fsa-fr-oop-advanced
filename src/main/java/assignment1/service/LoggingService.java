package assignment1.service;

import assignment1.model.Order;

/**
 * Service for logging operations.
 * Single Responsibility - only handles logging.
 */
public class LoggingService {

    /**
     * Logs order creation.
     * 
     * @param order the created order
     */
    public void logOrderCreated(Order order) {
        log("Order created: " + order.getOrderId() + " for customer " + order.getCustomerId());
    }

    /**
     * Logs order cancellation.
     * 
     * @param order the cancelled order
     */
    public void logOrderCancelled(Order order) {
        log("Order cancelled: " + order.getOrderId());
    }

    /**
     * Logs order shipment.
     * 
     * @param order the shipped order
     */
    public void logOrderShipped(Order order) {
        log("Order shipped: " + order.getOrderId() + " - Tracking: " + order.getTrackingNumber());
    }

    /**
     * Logs an error.
     * 
     * @param message the error message
     */
    public void logError(String message) {
        System.out.println("[ERROR] " + message);
    }

    private void log(String message) {
        System.out.println("[LOG] " + message);
    }
}
