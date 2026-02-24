package assignment1.notification;

import assignment1.model.Order;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite notification service that sends to multiple channels.
 * Implements the Composite pattern for notification distribution.
 */
public class CompositeNotificationService implements NotificationService {
    
    private final List<NotificationService> services;

    public CompositeNotificationService() {
        this.services = new ArrayList<>();
    }

    /**
     * Adds a notification service to the composite.
     * 
     * @param service the notification service to add
     */
    public void addService(NotificationService service) {
        services.add(service);
    }

    /**
     * Removes a notification service from the composite.
     * 
     * @param service the notification service to remove
     */
    public void removeService(NotificationService service) {
        services.remove(service);
    }

    @Override
    public void sendOrderConfirmation(Order order) {
        for (NotificationService service : services) {
            service.sendOrderConfirmation(order);
        }
    }

    @Override
    public void sendOrderCancellation(Order order) {
        for (NotificationService service : services) {
            service.sendOrderCancellation(order);
        }
    }

    @Override
    public void sendShippingNotification(Order order) {
        for (NotificationService service : services) {
            service.sendShippingNotification(order);
        }
    }
}
