import Decorator_pattern.*;
import factory_pattern.*;
import strategy_pattern.*;
import template_pattern.*;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        TreePost post = TreePostFactory.createPost("sell");

        List<String> decorators = Arrays.asList("featured", "urgent");

        for (String decorator : decorators) {
            post = PostDecoratorFactory.applyDecorator(post, decorator);
        }

        PricingStrategy pricingStrategy =
                PricingStrategyFactory.getStrategy("fixed");

        PostPublishTemplate publishProcess =
                new TreeMarketplacePost(post, pricingStrategy);

        publishProcess.publishPost();
    }
}
