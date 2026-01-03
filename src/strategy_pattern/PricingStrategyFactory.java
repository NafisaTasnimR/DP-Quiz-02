package strategy_pattern;

public class PricingStrategyFactory {

    public static PricingStrategy getStrategy(String type) {

        return switch (type.toLowerCase()) {
            case "fixed" -> new FixedPrice();
            case "negotiable" -> new NegotiablePrice();
            case "free" -> new FreePrice();
            default -> throw new IllegalArgumentException("Invalid pricing strategy");
        };
    }
}

