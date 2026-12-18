package com.practice;

public class RuleParser {
    private Registry<Action> actions;

    public RuleParser(Registry<Action> actions) {
        this.actions = actions;
    }

    public Rule parse(String text) throws InvalidRuleException {
        String[] words = text.trim().split("\\s+");

        if (words.length != 6) {
            throw new InvalidRuleException("A rule must look like: IF health < 50 THEN retreat");
        }
        if (!words[0].equalsIgnoreCase("IF")) {
            throw new InvalidRuleException("A rule must start with IF.");
        }
        if (!words[4].equalsIgnoreCase("THEN")) {
            throw new InvalidRuleException("Missing THEN.");
        }
        if (!words[1].equalsIgnoreCase("health")) {
            throw new InvalidRuleException("Unknown property: " + words[1]);
        }

        int number;
        try {
            number = Integer.parseInt(words[3]);
        } catch (NumberFormatException e) {
            throw new InvalidRuleException("Not a number: " + words[3]);
        }

        Condition condition;
        if (words[2].equals("<")) {
            condition = new HealthBelow(number);
        } else if (words[2].equals(">")) {
            condition = new HealthAbove(number);
        } else {
            throw new InvalidRuleException("Unknown comparison: " + words[2]);
        }

        Action action;
        try {
            action = actions.get(words[5].toLowerCase());
        } catch (NotFoundException e) {
            throw new InvalidRuleException("Unknown action: " + words[5]);
        }

        return new Rule(condition, action);
    }
}