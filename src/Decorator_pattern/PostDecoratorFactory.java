package Decorator_pattern;

import factory_pattern.TreePost;

public class PostDecoratorFactory {

    public static TreePost applyDecorator(TreePost post, String decoratorType) {

        return switch (decoratorType.toLowerCase()) {
            case "featured" -> new FeaturedPost(post);
            case "urgent" -> new UrgentPost(post);
            default -> post;
        };
    }
}

