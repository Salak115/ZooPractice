package com.practice;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Colonist ana = new Colonist("Ana", 100, 20);
        Colonist ben = new Colonist("Ben", 80, 15);
        Enemy goblin = new Enemy("Goblin", 50, 30);

        ana.gather();

        List<Fighter> fighters = new ArrayList<>();
        fighters.add(ana);
        fighters.add(goblin);

        for (Fighter f : fighters) {
            f.attack(ben);
        }

        System.out.println("Ben health: " + ben.getHealth());
    }
}