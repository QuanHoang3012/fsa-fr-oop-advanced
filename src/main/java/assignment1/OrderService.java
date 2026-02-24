package assignment1;

import assignment1.discount.DiscountStrategyFactory;
import assignment1.model.Order;
import assignment1.model.OrderItem;
import assignment1.model.OrderStatus;
import assignment1.model.Product;
import assignment1.notification.CompositeNotificationService;
import assignment1.notification.EmailNotificationService;
import assignment1.notification.NotificationService;
import assignment1.notification.SmsNotificationService;
import assignment1.payment.PaymentProcessor;
import assignment1.payment.PaymentProcessorFactory;
import assignment1.service.AnalyticsService;
import assignment1.service.LoggingService;
import assignment1.service.StockManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Refactored OrderService - now acts as an orchestrator.
 * Follows Single Responsibility Principle - only coordinates order operations.
 * Follows Dependency Inversion Principle - depends on abstractions.
 */
public class OrderService {
    
    private final Map<String, Order> orders;
    private final StockManager stockManager;
    private final DiscountStrategyFactory discountFactory;
    private final PaymentProcessorFactory paymentFactory;
    private final NotificationService notificationService;
    private final LoggingService loggingService;
    private final AnalyticsService analyticsService;

    /**
     * Default constructor with standard dependencies.
     */
    public OrderService() {
        this(
            new StockManager(),
            new DiscountStrategyFactory(),
            new PaymentProcessorFactory(),
            createDefaultNotificationService(),
            new LoggingService(),
            new AnalyticsService()
        );
    }

    /**
     * Constructor with dependency injection for testability.
     * Follows Dependency Inversion Principle.
     */
    public OrderService(
            StockManager stockManager,
            DiscountStrategyFactory discountFactory,
            PaymentProcessorFactory paymentFactory,
            NotificationService notificationService,
            LoggingService loggingService,
            AnalyticsService analyticsService) {
        this.orders = new HashMap<>();
        this.stockManager = stockManager;
        this.discountFactory = discountFactory;
        this.paymentFactory = paymentFactory;
        this.notificationService = notificationService;
        this.loggingService = loggingService;
        this.analyticsService = analyticsService;
    }

    private static NotificationService createDefaultNotificationService() {
        CompositeNotificationService composite = new CompositeNotificationService();
        composite.addService(new EmailNotificationService());
        composite.addService(new SmsNotificationService());
        return composite;
    }

    /**
     * Creates a new order.
     * 
     * @param customerId the customer ID
     * @param customerEmail the customer email
     * @param productIds the list of product IDs to order
     * @param paymentMethod the payment method
     * @param shippingAddress the shipping address
     * @return the order ID if successful, null otherwise
     */
    public String createOrder(String customerId, String customerEmail, List<String> productIds,
                              String paymentMethod, String shippingAddress) {
        
        // Validate payment method
        PaymentProcessor paymentProcessor = paymentFactory.getProcessor(paymentMethod);
        if (paymentProcessor == null) {
            loggingService.logError("Unsupported payment method: " + paymentMethod);
            return null;
        }

        // Validate products and calculate total
        List<OrderItem> orderItems = new ArrayList<>();
        List<String> reservedProducts = new ArrayList<>();
        double subtotal = 0;

        for (String productId : productIds) {
            Optional<Product> productOpt = stockManager.findProduct(productId);
            
            if (!productOpt.isPresent()) {
                loggingService.logError("Product not found: " + productId);
                releaseReservedStock(reservedProducts);
                return null;
            }

            Product product = productOpt.get();
            
            if (!stockManager.reserveStock(productId)) {
                loggingService.logError("Out of stock: " + product.getName());
                releaseReservedStock(reservedProducts);
                return null;
            }
            
            reservedProducts.add(productId);

            // Apply discount using strategy pattern
            double discountedPrice = discountFactory.calculateDiscountedPrice(product);
            subtotal += discountedPrice;
            
            orderItems.add(new OrderItem(productId, product.getName(), discountedPrice, 1));
        }

        // Apply payment fees
        double total = paymentProcessor.calculateTotalWithFees(subtotal);

        // Process payment
        if (!paymentProcessor.processPayment(total)) {
            loggingService.logError("Payment failed!");
            analyticsService.trackPaymentFailure(total, paymentMethod);
            releaseReservedStock(reservedProducts);
            return null;
        }

        // Create order
        String orderId = "ORD-" + System.currentTimeMillis();
        Order order = new Order(orderId, customerId, customerEmail, orderItems, total, shippingAddress);
        orders.put(orderId, order);

        // Send notifications
        notificationService.sendOrderConfirmation(order);

        // Log and track
        loggingService.logOrderCreated(order);
        analyticsService.trackNewOrder(order, paymentMethod);

        return orderId;
    }

    /**
     * Cancels an existing order.
     * 
     * @param orderId the order ID to cancel
     */
    public void cancelOrder(String orderId) {
        Order order = orders.get(orderId);
        
        if (order == null) {
            loggingService.logError("Order not found: " + orderId);
            return;
        }

        if (order.getStatus() != OrderStatus.CONFIRMED) {
            loggingService.logError("Cannot cancel order in status: " + order.getStatus());
            return;
        }

        order.setStatus(OrderStatus.CANCELLED);

        // Restore stock
        for (OrderItem item : order.getItems()) {
            stockManager.releaseStock(item.getProductId());
        }

        // Send notifications
        notificationService.sendOrderCancellation(order);
        
        // Log and track
        loggingService.logOrderCancelled(order);
        analyticsService.trackCancellation(order);
    }

    /**
     * Ships an order.
     * 
     * @param orderId the order ID to ship
     * @param trackingNumber the tracking number
     */
    public void shipOrder(String orderId, String trackingNumber) {
        Order order = orders.get(orderId);
        
        if (order == null) {
            loggingService.logError("Order not found: " + orderId);
            return;
        }

        if (order.getStatus() != OrderStatus.CONFIRMED) {
            loggingService.logError("Cannot ship order in status: " + order.getStatus());
            return;
        }

        order.setStatus(OrderStatus.SHIPPED);
        order.setTrackingNumber(trackingNumber);

        // Send notifications
        notificationService.sendShippingNotification(order);
        
        // Log
        loggingService.logOrderShipped(order);
    }

    /**
     * Gets an order by ID.
     * 
     * @param orderId the order ID
     * @return Optional containing the order if found
     */
    public Optional<Order> getOrder(String orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }

    /**
     * Prints all orders to console.
     */
    public void printAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        
        for (Order order : orders.values()) {
            System.out.println("Order: " + order.getOrderId() 
                    + " - Status: " + order.getStatus() 
                    + " - Total: $" + String.format("%.2f", order.getTotal()));
        }
    }

    private void releaseReservedStock(List<String> productIds) {
        for (String productId : productIds) {
            stockManager.releaseStock(productId);
        }
    }
}
