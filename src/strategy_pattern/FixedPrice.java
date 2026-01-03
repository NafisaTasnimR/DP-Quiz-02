package strategy_pattern;

public class FixedPrice implements PricingStrategy {
    public double calculatePrice(double basePrice) {
        return basePrice;
    }
}
