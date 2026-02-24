package assignment1.notification;

import assignment1.model.Order;

/**
 * SMS notification service implementation.
 * Handles all SMS-related notifications.
 */
public class SmsNotificationService implements NotificationService {

    @Override
    public void sendOrderConfirmation(Order order) {
        System.out.println("[SMS] Order " + order.getOrderId() + " confirmed! Total: $" 
                + String.format("%.2f", order.getTotal()));
    }

    @Override
    public void sendOrderCancellation(Order order) {
        System.out.println("[SMS] Order " + order.getOrderId() + " has been cancelled.");
    }

    @Override
    public void sendShippingNotification(Order order) {
        System.out.println("[SMS] Order shipped! Tracking: " + order.getTrackingNumber());
    }
}
