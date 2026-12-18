package com.practice;

import java.util.HashMap;
import java.util.Map;

public class Stockpile {
    private Map<ResourceType, Integer> amounts = new HashMap<>();

    public void add(ResourceType type, int amount) {
        amounts.put(type, getAmount(type) + amount);
    }

    public void add(ResourceType type) {
        add(type, 1);
    }

    public int getAmount(ResourceType type) {
        return amounts.getOrDefault(type, 0);
    }
}