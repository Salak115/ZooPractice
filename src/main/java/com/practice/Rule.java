package com.practice;

public class Rule {
    private Condition condition;
    private Action action;

    public Rule(Condition condition, Action action) throws InvalidRuleException {
        if (condition == null || action == null) {
            throw new InvalidRuleException("A rule needs both a condition and an action.");
        }
        this.condition = condition;
        this.action = action;
    }

    public void apply(Entity entity) {
        if (condition.isTrue(entity)) {
            action.run(entity);
        }
    }
}