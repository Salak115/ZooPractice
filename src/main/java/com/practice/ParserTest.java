package com.practice;

public class ParserTest {
    public static void main(String[] args) {
        Registry<Action> actions = new Registry<>();
        actions.register("retreat", new RetreatAction());

        RuleParser parser = new RuleParser(actions);

        Colonist ana = new Colonist("Ana", 100, 20);
        ana.takeDamage(60);

        String[] texts = {
                "IF health < 50 THEN retreat",
                "IF health > 80 THEN retreat",
                "IF health < abc THEN retreat",
                "IF mana < 50 THEN retreat",
                "IF health < 50 THEN dance",
                "health < 50 retreat"
        };

        for (String text : texts) {
            System.out.println("Rule: " + text);
            try {
                Rule rule = parser.parse(text);
                System.out.println("  parsed OK");
                rule.apply(ana);
            } catch (InvalidRuleException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }
    }
}