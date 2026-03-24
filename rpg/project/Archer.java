package com.rpg.project;

public class Archer extends Character {
    private int accuracy;

    public Archer(String name, int level, int hp, int dmg, int def, int accuracy, Weapon w) {
        super(name, level, hp, dmg, def, w, "Archer");
        this.accuracy = accuracy;
    }

    @Override
    public void attack(Destructible target) {
        if (!this.isAlive()) {
            System.out.println(getName() + " cannot attack.");
            return;
        }

        System.out.println(getName() + " fires a Precise Shot! (Accuracy: " + accuracy + "%)");
        int rawDamage = getDamage() + getWeapon().getDamage();
        target.takeDamage(rawDamage);
    }
}
