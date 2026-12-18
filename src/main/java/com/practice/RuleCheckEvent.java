package com.practice;

import java.util.PriorityQueue;

public class RuleCheckEvent extends Event {
    private Entity entity;
    private PriorityQueue<Event> queue;
    private int interval;
    private int endTime;

    public RuleCheckEvent(int time, Entity entity, PriorityQueue<Event> queue,
                          int interval, int endTime) {
        super(time);
        this.entity = entity;
        this.queue = queue;
        this.interval = interval;
        this.endTime = endTime;
    }

    @Override
    public void execute() {
        System.out.println("Checking rules of " + entity.getName());
        entity.applyRules();

        int nextTime = getTime() + interval;
        if (nextTime <= endTime) {
            queue.add(new RuleCheckEvent(nextTime, entity, queue, interval, endTime));
        }
    }
}