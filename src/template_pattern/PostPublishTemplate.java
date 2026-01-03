package template_pattern;

import factory_pattern.TreePost;
import strategy_pattern.PricingStrategy;

public abstract class PostPublishTemplate {

    protected TreePost post;
    protected PricingStrategy pricingStrategy;

    public final void publishPost() {
        validatePost();
        applyPricing();
        savePost();
        notifyUsers();
    }

    protected abstract void validatePost();

    protected void applyPricing() {
        double finalPrice = pricingStrategy.calculatePrice(post.getPrice());
        System.out.println("Final Price: " + finalPrice);
    }

    protected void savePost() {
        System.out.println("Post saved successfully.");
    }

    protected void notifyUsers() {
        System.out.println("Users notified about new post.");
    }
}

