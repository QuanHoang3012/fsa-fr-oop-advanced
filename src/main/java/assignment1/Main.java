package assignment1;

import java.util.Arrays;

/**
 * Main class demonstrating the refactored Order Processing System.
 * 
 * The OrderService now follows SOLID principles:
 * - SRP: Each class has a single responsibility
 * - OCP: New discounts/payment methods can be added without modifying existing code
 * - LSP: All strategy implementations are interchangeable
 * - ISP: Small, focused interfaces
 * - DIP: High-level modules depend on abstractions
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Refactored Order Processing System ===\n");
        
        // The OrderService now uses dependency injection and follows SOLID principles
        OrderService service = new OrderService();

        // Create an order - the system now uses:
        // - Strategy pattern for discounts (ElectronicsDiscount, ClothingDiscount)
        // - Strategy pattern for payments (CreditCardProcessor, PayPalProcessor, etc.)
        // - Composite pattern for notifications (Email + SMS)
        // - Proper domain models (Product, Order, OrderItem)
        String orderId = service.createOrder(
                "CUST-001",
                "john@example.com",
                Arrays.asList("P001", "P002"),  // Laptop (electronics) + T-Shirt (clothing)
                "CREDIT_CARD",
                "123 Main St, City"
        );

        if (orderId != null) {
            System.out.println("\n=== Order Created: " + orderId + " ===\n");
            
            // Ship the order
            service.shipOrder(orderId, "TRACK-12345");
        }

        System.out.println("\n=== All Orders ===");
        service.printAllOrders();
        
    }
}
