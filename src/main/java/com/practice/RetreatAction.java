package com.practice;

public class RetreatAction implements Action {

    @Override
    public void run(Entity entity) {
        System.out.println(entity.getName() + " retreats!");
    }
}