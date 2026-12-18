package com.practice;

public class HealthBelow implements Condition {
    private int limit;

    public HealthBelow(int limit) {
        this.limit = limit;
    }

    @Override
    public boolean isTrue(Entity entity) {
        return entity.getHealth() < limit;
    }
}