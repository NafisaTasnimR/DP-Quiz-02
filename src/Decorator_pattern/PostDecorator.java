package Decorator_pattern;

import factory_pattern.TreePost;

abstract class PostDecorator implements TreePost {
    protected TreePost post;

    public PostDecorator(TreePost post) {
        this.post = post;
    }
}

