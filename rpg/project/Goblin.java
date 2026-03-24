package com.rpg.project;

public class Goblin extends Enemy {
    public Goblin() {
        super(
            "Goblin Scout",
            2,
            70,
            10,
            2,
            new Weapon("Rusty Dagger", "Melee", 5, "Quick Stab"),
            "Goblin",
            15
        );
    }

    @Override
    public void attack(Destructible target) {
        System.out.println(getName() + " slashes wildly!");
        super.attack(target);
    }
}
