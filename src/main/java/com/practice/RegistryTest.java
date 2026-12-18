package com.practice;

public class RegistryTest {
    public static void main(String[] args) {
        Registry<Action> actions = new Registry<>();
        actions.register("retreat", new RetreatAction());

        Registry<Colonist> colonists = new Registry<>();
        colonists.register("ana", new Colonist("Ana", 100, 20));

        try {
            Action action = actions.get("retreat");
            Colonist colonist = colonists.get("ana");
            action.run(colonist);

            actions.get("dance");
        } catch (NotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}