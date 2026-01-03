package Decorator_pattern;

import factory_pattern.TreePost;

public class UrgentPost extends PostDecorator {
    public UrgentPost(TreePost post) {
        super(post);
    }

    public String getDetails() {
        return post.getDetails() + " [Urgent]";
    }

    public double getPrice() {
        return post.getPrice() + 50;
    }
}
