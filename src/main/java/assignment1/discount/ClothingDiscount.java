package assignment1.discount;

import assignment1.model.Product;
import assignment1.model.ProductCategory;

/**
 * Discount strategy for clothing.
 * Applies 10% discount on all clothing items.
 */
public class ClothingDiscount implements DiscountStrategy {
    
    private static final double DISCOUNT_RATE = 0.10;

    @Override
    public double applyDiscount(Product product, double originalPrice) {
        if (appliesTo(product)) {
            return originalPrice * (1 - DISCOUNT_RATE);
        }
        return originalPrice;
    }

    @Override
    public boolean appliesTo(Product product) {
        return product.getCategory() == ProductCategory.CLOTHING;
    }
}
