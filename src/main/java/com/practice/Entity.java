package com.practice;

import java.util.ArrayList;
import java.util.List;

public abstract class Entity {
    private String name;
    private int health;
    private List<Rule> rules = new ArrayList<>();

    public Entity(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void takeDamage(int amount) {
        health = health - amount;
        if (health < 0) {
            health = 0;
        }
    }

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public void applyRules() {
        for (Rule r : rules) {
            r.apply(this);
        }
    }

    public abstract void act();
}