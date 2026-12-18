package com.practice;

public class RuleTest {
    public static void main(String[] args) {
        Colonist ana = new Colonist("Ana", 100, 20);

        try {
            Rule rule = new Rule(new HealthBelow(50), new RetreatAction());

            System.out.println("Ana health: " + ana.getHealth());
            rule.apply(ana);

            ana.takeDamage(60);
            System.out.println("Ana health: " + ana.getHealth());
            rule.apply(ana);
        } catch (InvalidRuleException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Rule broken = new Rule(null, new RetreatAction());
            broken.apply(ana);
        } catch (InvalidRuleException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}