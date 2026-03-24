package com.rpg.project;

public class Warrior extends Character {
    private int armorValue;

    public Warrior(String name, int level, int hp, int dmg, int def, int armor, Weapon w) {
        super(name, level, hp, dmg, def, w, "Warrior");
        this.armorValue = armor;
    }

    @Override
    public void attack(Destructible target) {
        if (!this.isAlive()) {
            System.out.println(getName() + " cannot attack.");
            return;
        }

        int rawDamage = (int) ((getDamage() + getWeapon().getDamage()) * 1.5);
        System.out.println(getName() + " uses Power Smash! (1.5x Damage)");
        target.takeDamage(rawDamage);
    }

    @Override
    public void takeDamage(int amount) {
        int reducedDamage = amount - armorValue;
        super.takeDamage(Math.max(0, reducedDamage));
    }

    public int getArmorValue() {
        return armorValue;
    }
}
