package com.rpg.project;

public class Orc extends Enemy {
    public Orc() {
        super(
            "Orc Brute",
            3,
            110,
            14,
            4,
            new Weapon("Heavy Axe", "Melee", 8, "Crushing Swing"),
            "Orc",
            25
        );
    }

    @Override
    public void attack(Destructible target) {
        System.out.println(getName() + " swings a brutal axe!\n");
        super.attack(target, 4);
    }
}
