package com.practice;

public class HealthAbove implements Condition {
    private int limit;

    public HealthAbove(int limit) {
        this.limit = limit;
    }

    @Override
    public boolean isTrue(Entity entity) {
        return entity.getHealth() > limit;
    }
}