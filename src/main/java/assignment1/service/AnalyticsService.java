package assignment1.service;

import assignment1.model.Order;

/**
 * Service for analytics tracking.
 * Single Responsibility - only handles analytics.
 */
public class AnalyticsService {

    /**
     * Tracks a new order for analytics.
     * 
     * @param order the order to track
     * @param paymentMethod the payment method used
     */
    public void trackNewOrder(Order order, String paymentMethod) {
        System.out.println("[ANALYTICS] New order: $" + String.format("%.2f", order.getTotal()) 
                + " via " + paymentMethod);
    }

    /**
     * Tracks an order cancellation.
     * 
     * @param order the cancelled order
     */
    public void trackCancellation(Order order) {
        System.out.println("[ANALYTICS] Order cancelled: " + order.getOrderId() 
                + " - Lost revenue: $" + String.format("%.2f", order.getTotal()));
    }

    /**
     * Tracks a payment failure.
     * 
     * @param amount the amount that failed to process
     * @param paymentMethod the payment method used
     */
    public void trackPaymentFailure(double amount, String paymentMethod) {
        System.out.println("[ANALYTICS] Payment failed: $" + String.format("%.2f", amount) 
                + " via " + paymentMethod);
    }
}
