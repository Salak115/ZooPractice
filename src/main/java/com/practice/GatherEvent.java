package com.practice;

public class GatherEvent extends Event {
    private Gatherer worker;

    public GatherEvent(int time, Gatherer worker) {
        super(time);
        this.worker = worker;
    }

    @Override
    public void execute() {
        worker.gather();
    }
}