package com.practice;

import java.util.PriorityQueue;

public class FullSimulation {
    public static void main(String[] args) {
        try {
            Colonist ana = new Colonist("Ana", 100, 20);
            Enemy goblin = new Enemy("Goblin", 50, 30);

            ana.addRule(new Rule(new HealthBelow(50), new RetreatAction()));
            goblin.addRule(new Rule(new HealthBelow(20), new RetreatAction()));

            PriorityQueue<Event> queue = new PriorityQueue<>();
            queue.add(new RuleCheckEvent(5, ana, queue, 10, 36));
            queue.add(new RuleCheckEvent(6, goblin, queue, 10, 36));
            queue.add(new AttackEvent(10, goblin, ana));
            queue.add(new AttackEvent(20, goblin, ana));
            queue.add(new AttackEvent(22, ana, goblin));
            queue.add(new AttackEvent(30, goblin, ana));
            queue.add(new AttackEvent(32, ana, goblin));

            while (!queue.isEmpty()) {
                Event e = queue.poll();
                System.out.print("[t=" + e.getTime() + "] ");
                e.execute();
            }

            System.out.println("Final: Ana health " + ana.getHealth()
                    + ", Goblin health " + goblin.getHealth());
        } catch (InvalidRuleException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}