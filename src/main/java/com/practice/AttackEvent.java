package com.practice;

public class AttackEvent extends Event {
    private Fighter attacker;
    private Entity target;

    public AttackEvent(int time, Fighter attacker, Entity target) {
        super(time);
        this.attacker = attacker;
        this.target = target;
    }

    @Override
    public void execute() {
        attacker.attack(target);
    }
}