package assignment1.notification;

import assignment1.model.Order;

/**
 * Interface for notification services.
 * Follows Interface Segregation Principle - focused notification contract.
 */
public interface NotificationService {
    
    /**
     * Sends order confirmation notification.
     * 
     * @param order the confirmed order
     */
    void sendOrderConfirmation(Order order);
    
    /**
     * Sends order cancellation notification.
     * 
     * @param order the cancelled order
     */
    void sendOrderCancellation(Order order);
    
    /**
     * Sends shipping notification.
     * 
     * @param order the shipped order
     */
    void sendShippingNotification(Order order);
}
