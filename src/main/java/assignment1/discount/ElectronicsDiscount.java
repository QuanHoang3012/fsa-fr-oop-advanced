package assignment1.discount;

import assignment1.model.Product;
import assignment1.model.ProductCategory;

/**
 * Discount strategy for electronics.
 * Applies 5% discount on electronics priced over $500.
 */
public class ElectronicsDiscount implements DiscountStrategy {
    
    private static final double DISCOUNT_RATE = 0.05;
    private static final double MINIMUM_PRICE = 500.0;

    @Override
    public double applyDiscount(Product product, double originalPrice) {
        if (appliesTo(product) && originalPrice > MINIMUM_PRICE) {
            return originalPrice * (1 - DISCOUNT_RATE);
        }
        return originalPrice;
    }

    @Override
    public boolean appliesTo(Product product) {
        return product.getCategory() == ProductCategory.ELECTRONICS;
    }
}
