package com.practice;

import java.util.PriorityQueue;

public class Simulation {
    public static void main(String[] args) {
        Colonist ana = new Colonist("Ana", 100, 20);
        Colonist ben = new Colonist("Ben", 80, 15);
        Enemy goblin = new Enemy("Goblin", 50, 30);

        PriorityQueue<Event> queue = new PriorityQueue<>();
        queue.add(new AttackEvent(30, goblin, ana));
        queue.add(new GatherEvent(5, ana));
        queue.add(new AttackEvent(40, ana, goblin));
        queue.add(new GatherEvent(10, ben));

        while (!queue.isEmpty()) {
            Event e = queue.poll();
            System.out.print("[t=" + e.getTime() + "] ");
            e.execute();
        }

        System.out.println("Ana health: " + ana.getHealth());
        System.out.println("Goblin health: " + goblin.getHealth());
    }
}