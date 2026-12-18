package com.practice;

public class Enemy extends Entity implements Fighter {
    private int damage;

    public Enemy(String name, int health, int damage) {
        super(name, health);
        this.damage = damage;
    }

    @Override
    public void act() {
        System.out.println(getName() + " is looking for a target.");
    }

    @Override
    public void attack(Entity target) {
        System.out.println(getName() + " attacks " + target.getName() + "!");
        target.takeDamage(damage);
    }
}