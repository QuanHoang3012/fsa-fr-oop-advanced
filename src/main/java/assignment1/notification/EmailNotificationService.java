package assignment1.notification;

import assignment1.model.Order;

/**
 * Email notification service implementation.
 * Handles all email-related notifications.
 */
public class EmailNotificationService implements NotificationService {

    @Override
    public void sendOrderConfirmation(Order order) {
        System.out.println("[EMAIL] Sending to " + order.getCustomerEmail() + "...");
        System.out.println("[EMAIL] Subject: Order Confirmed - " + order.getOrderId());
        System.out.println("[EMAIL] Body: Your order total is $" + String.format("%.2f", order.getTotal()));
    }

    @Override
    public void sendOrderCancellation(Order order) {
        System.out.println("[EMAIL] Sending to " + order.getCustomerEmail() + "...");
        System.out.println("[EMAIL] Subject: Order Cancelled - " + order.getOrderId());
        System.out.println("[EMAIL] Body: Your order " + order.getOrderId() + " has been cancelled.");
    }

    @Override
    public void sendShippingNotification(Order order) {
        System.out.println("[EMAIL] Sending to " + order.getCustomerEmail() + "...");
        System.out.println("[EMAIL] Subject: Order Shipped - " + order.getOrderId());
        System.out.println("[EMAIL] Body: Your order has been shipped! Tracking: " + order.getTrackingNumber());
    }
}
