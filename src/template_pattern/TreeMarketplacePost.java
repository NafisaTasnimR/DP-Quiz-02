package template_pattern;

import factory_pattern.TreePost;
import strategy_pattern.PricingStrategy;

public class TreeMarketplacePost extends PostPublishTemplate {

    public TreeMarketplacePost(TreePost post, PricingStrategy pricingStrategy) {
        this.post = post;
        this.pricingStrategy = pricingStrategy;
    }

    protected void validatePost() {
        System.out.println("Validating tree post...");
        System.out.println("Post Details: " + post.getDetails());
    }
}
