package factory_pattern;

public class TreePostFactory {
    public static TreePost createPost(String type) {
        return switch (type.toLowerCase()) {
            case "sell" -> new SellPost();
            case "donate" -> new DonatePost();
            case "exchange" -> new ExchangePost();
            default -> throw new IllegalArgumentException("Invalid post type");
        };
    }
}
