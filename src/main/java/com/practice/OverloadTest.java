package com.practice;

public class OverloadTest {

    static double half(double x) {
        return x / 2;
    }

    public static void main(String[] args) {
        Colonist ana = new Colonist("Ana", 100, 20);
        Enemy goblin = new Enemy("Goblin", 50, 30);

        ana.attack(goblin);
        System.out.println("Goblin health: " + goblin.getHealth());
        ana.attack(goblin, 10);
        System.out.println("Goblin health: " + goblin.getHealth());

        Stockpile stock = new Stockpile();
        stock.add(ResourceType.WOOD, 10);
        stock.add(ResourceType.WOOD);
        stock.add(ResourceType.STONE, 5);

        for (ResourceType type : ResourceType.values()) {
            System.out.println(type + ": " + stock.getAmount(type));
        }

        System.out.println("Half of 5 is " + half(5));
    }
}