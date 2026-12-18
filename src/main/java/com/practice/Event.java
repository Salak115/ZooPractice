package com.practice;

public abstract class Event implements Comparable<Event> {
    private int time;

    public Event(int time) {
        this.time = time;
    }

    public int getTime() {
        return time;
    }

    public abstract void execute();

    @Override
    public int compareTo(Event other) {
        return Integer.compare(this.time, other.time);
    }
}