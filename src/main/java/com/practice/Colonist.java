package com.practice;

public class Colonist extends Entity implements Gatherer, Fighter {
    private int attackPower;

    public Colonist(String name, int health, int attackPower) {
        super(name, health);
        this.attackPower = attackPower;
    }

    @Override
    public void act() {
        System.out.println(getName() + " is waiting for orders.");
    }

    @Override
    public void gather() {
        System.out.println(getName() + " is gathering wood.");
    }

    @Override
    public void attack(Entity target) {
        System.out.println(getName() + " attacks " + target.getName() + "!");
        target.takeDamage(attackPower);
    }

    public void attack(Entity target, int bonus) {
        System.out.println(getName() + " attacks " + target.getName()
                + " with a bonus of " + bonus + "!");
        target.takeDamage(attackPower + bonus);
    }
}