package com.rpg.project;

public class Healer extends Character {
    private int healingPower;

    public Healer(String name, int level, int maxHealthPoints, int damage, int defense, Weapon weapon, int healingPower) {
        super(name, level, maxHealthPoints, damage, defense, weapon, "Healer");
        this.healingPower = healingPower;
    }

    @Override
    public void displayCharacterDetails() {
        super.displayCharacterDetails();
        System.out.println("Healing Power: " + (healingPower + (getLevel() * 3)));
    }

    public void heal() {
        int totalHeal = healingPower + (getLevel() * 3);
        setHealthPoints(Math.min(getHealthPoints() + totalHeal, getMaxHealthPoints()));
        System.out.println("✨ " + getName() + " casts healing! Current HP: " + getHealthPoints());
    }

    public void healAlly(Character ally) {
        int totalHeal = healingPower + (getLevel() * 3);
        ally.setHealthPoints(Math.min(ally.getHealthPoints() + totalHeal, ally.getMaxHealthPoints()));
        System.out.println("💚 Restored " + totalHeal + " HP to " + ally.getName() + "!");
    }
}
