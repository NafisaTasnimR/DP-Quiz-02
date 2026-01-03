package Decorator_pattern;

import factory_pattern.TreePost;

public class FeaturedPost extends PostDecorator {
    public FeaturedPost(TreePost post) {
        super(post);
    }

    public String getDetails() {
        return post.getDetails() + " [Featured]";
    }

    public double getPrice() {
        return post.getPrice() + 100;
    }
}
