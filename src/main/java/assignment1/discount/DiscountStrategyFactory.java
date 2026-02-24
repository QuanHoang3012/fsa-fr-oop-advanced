package assignment1.discount;

import java.util.ArrayList;
import java.util.List;

import assignment1.model.Product;

/**
 * Factory for creating and managing discount strategies.
 * Centralizes discount strategy selection logic.
 */
public class DiscountStrategyFactory {
    
    private final List<DiscountStrategy> strategies;
    private final DiscountStrategy defaultStrategy;

    public DiscountStrategyFactory() {
        this.strategies = new ArrayList<>();
        this.defaultStrategy = new NoDiscount();
        
        // Register default discount strategies
        strategies.add(new ElectronicsDiscount());
        strategies.add(new ClothingDiscount());
    }

    /**
     * Adds a new discount strategy to the factory.
     * Allows runtime extension of discount rules.
     * 
     * @param strategy the discount strategy to add
     */
    public void addStrategy(DiscountStrategy strategy) {
        strategies.add(strategy);
    }

    /**
     * Gets the appropriate discount strategy for a product.
     * 
     * @param product the product to find a discount for
     * @return the matching discount strategy, or NoDiscount if none applies
     */
    public DiscountStrategy getStrategy(Product product) {
        for (DiscountStrategy strategy : strategies) {
            if (strategy.appliesTo(product)) {
                return strategy;
            }
        }
        return defaultStrategy;
    }

    /**
     * Calculates the discounted price for a product.
     * 
     * @param product the product to discount
     * @return the discounted price
     */
    public double calculateDiscountedPrice(Product product) {
        DiscountStrategy strategy = getStrategy(product);
        return strategy.applyDiscount(product, product.getPrice());
    }
}
