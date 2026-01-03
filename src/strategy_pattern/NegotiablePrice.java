package strategy_pattern;

public class NegotiablePrice implements PricingStrategy {
    public double calculatePrice(double basePrice) {
        return basePrice * 0.9;
    }
}
