# Order Processing System Refactoring

## Problem Analysis

The original `OrderService` class is a "God Class" that violates all SOLID principles:

### Identified Problems

1. **Single Responsibility Principle (SRP) Violation**
   - The class handles 8+ responsibilities: validation, pricing, discounts, payment processing, stock management, email notifications, SMS notifications, logging, and analytics
   - Any change to one concern requires modifying this massive class

2. **Open/Closed Principle (OCP) Violation**
   - Discount logic uses if-else chains based on product category
   - Adding new discount rules (e.g., "Black Friday 20% off") requires modifying the class
   - Payment processing is hardcoded; adding Crypto payment means editing `createOrder()`

3. **Liskov Substitution Principle (LSP) Violation**
   - No abstractions exist to enable substitution
   - Everything is concrete implementation

4. **Interface Segregation Principle (ISP) Violation**
   - No interfaces at all; the class is a monolith
   - Clients depend on the entire class even if they need only one feature

5. **Dependency Inversion Principle (DIP) Violation**
   - High-level order logic depends directly on low-level implementations
   - No abstractions for payment, notification, or discount strategies

6. **Type Safety Issues**
   - Uses `Object[]` arrays instead of proper domain models
   - No compile-time type checking, prone to runtime errors

---

## Solution Architecture

### Domain Models (Type Safety)

```
├── model/
│   ├── Product.java          - Product entity with proper fields
│   ├── Order.java            - Order entity with status enum
│   ├── OrderItem.java        - Individual line items
│   ├── OrderStatus.java      - Enum for order states
│   └── ProductCategory.java  - Enum for product categories
```

### Strategy Pattern for Discounts (OCP)

```
├── discount/
│   ├── DiscountStrategy.java      - Interface for discount calculation
│   ├── ElectronicsDiscount.java   - 5% off electronics > $500
│   ├── ClothingDiscount.java      - 10% off all clothing
│   ├── NoDiscount.java            - Default no discount
│   └── BlackFridayDiscount.java   - Easy to add new discounts!
```

**Benefits:**
- Add new discount rules by creating new classes, not modifying existing code
- Each discount is testable in isolation
- Discounts can be composed or chained

### Strategy Pattern for Payments (OCP)

```
├── payment/
│   ├── PaymentProcessor.java      - Interface for payment processing
│   ├── CreditCardProcessor.java   - Credit card with 3% fee
│   ├── PayPalProcessor.java       - PayPal with 2.5% fee
│   ├── BankTransferProcessor.java - Bank transfer, no fee
│   └── CryptoProcessor.java       - Easy to add new payment methods!
```

**Benefits:**
- New payment methods require zero changes to OrderService
- Each processor handles its own fee calculation and processing logic

### Notification Services (SRP)

```
├── notification/
│   ├── NotificationService.java   - Interface for notifications
│   ├── EmailNotification.java     - Email sender (easily swappable provider)
│   ├── SmsNotification.java       - SMS sender
│   └── CompositeNotification.java - Sends to multiple channels
```

**Benefits:**
- Change email provider by swapping one class
- Add push notifications without touching existing code

### Supporting Services (SRP)

```
├── service/
│   ├── StockManager.java     - Handles inventory operations
│   ├── Logger.java           - Logging abstraction
│   └── AnalyticsService.java - Analytics tracking
```

---

## SOLID Principles Applied

| Principle | How It's Applied |
|-----------|------------------|
| **SRP** | Each class has one reason to change. OrderService only orchestrates. |
| **OCP** | Strategy patterns allow extension without modification |
| **LSP** | All strategy implementations are interchangeable |
| **ISP** | Small, focused interfaces (DiscountStrategy, PaymentProcessor, etc.) |
| **DIP** | OrderService depends on abstractions, not concrete implementations |

---

## Class Diagram

```
                     ┌─────────────────────┐
                     │    OrderService     │
                     │   (Orchestrator)    │
                     └─────────┬───────────┘
                               │ depends on abstractions
         ┌─────────────────────┼─────────────────────┐
         │                     │                     │
         ▼                     ▼                     ▼
┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐
│DiscountStrategy│  │PaymentProcessor │  │NotificationSvc  │
│   <<interface>> │  │  <<interface>>  │  │  <<interface>>  │
└────────┬────────┘  └────────┬────────┘  └────────┬────────┘
         │                    │                    │
    ┌────┴────┐          ┌────┴────┐          ┌────┴────┐
    │         │          │         │          │         │
    ▼         ▼          ▼         ▼          ▼         ▼
┌───────┐ ┌───────┐  ┌───────┐ ┌───────┐  ┌───────┐ ┌───────┐
│Electr.│ │Clothng│  │Credit │ │PayPal │  │ Email │ │  SMS  │
│Discnt │ │Discnt │  │ Card  │ │       │  │       │ │       │
└───────┘ └───────┘  └───────┘ └───────┘  └───────┘ └───────┘
```

---

## Adding New Features (Examples)

### Adding Black Friday Discount
```java
// Just create a new class - no modification needed!
public class BlackFridayDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(Product product, double price) {
        return price * 0.80; // 20% off everything
    }
}
```

### Adding Crypto Payment
```java
// Just create a new class - no modification needed!
public class CryptoProcessor implements PaymentProcessor {
    @Override
    public double calculateFee(double amount) { return amount * 1.01; }
    
    @Override
    public boolean processPayment(double amount) { /* crypto logic */ }
}
```

### Changing Email Provider
```java
// Just swap the implementation!
NotificationService email = new SendGridEmailNotification(); // Instead of SmtpEmail
```

---

## File Structure After Refactoring

```
src/main/java/assignment1/
├── model/
│   ├── Product.java
│   ├── ProductCategory.java
│   ├── Order.java
│   ├── OrderItem.java
│   └── OrderStatus.java
├── discount/
│   ├── DiscountStrategy.java
│   ├── DiscountStrategyFactory.java
│   ├── ElectronicsDiscount.java
│   ├── ClothingDiscount.java
│   └── NoDiscount.java
├── payment/
│   ├── PaymentProcessor.java
│   ├── PaymentProcessorFactory.java
│   ├── CreditCardProcessor.java
│   ├── PayPalProcessor.java
│   └── BankTransferProcessor.java
├── notification/
│   ├── NotificationService.java
│   ├── EmailNotificationService.java
│   └── SmsNotificationService.java
├── service/
│   ├── StockManager.java
│   ├── LoggingService.java
│   └── AnalyticsService.java
├── OrderService.java (refactored - orchestration only)
└── Main.java
```
