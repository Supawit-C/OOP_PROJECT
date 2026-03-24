package com.rpg.project;

public class Character implements Destructible {
    protected String name;
    protected int level;
    protected int healthPoints;
    protected int maxHealthPoints;
    protected int damage;
    protected int defense;
    protected Weapon weapon;
    protected String characterClass;

    public Character(String name, int level, int maxHealthPoints, int damage, int defense, Weapon weapon, String characterClass) {
        this.name = name;
        this.level = level;
        this.maxHealthPoints = maxHealthPoints;
        this.healthPoints = maxHealthPoints;
        this.damage = damage;
        this.defense = defense;
        this.weapon = weapon;
        this.characterClass = characterClass;
    }

    public boolean isAlive() {
        return healthPoints > 0;
    }

    @Override
    public void takeDamage(int amount) {
        int actualDamage = amount - this.defense;
        if (actualDamage < 0) {
            actualDamage = 0;
        }

        this.healthPoints -= actualDamage;
        if (this.healthPoints < 0) {
            this.healthPoints = 0;
        }

        System.out.println(name + " takes " + actualDamage + " damage.");
        System.out.println(name + " HP: " + healthPoints + "/" + maxHealthPoints);

        if (isDestroyed()) {
            System.out.println("💀 " + name + " has been defeated!");
        }
    }

    @Override
    public boolean isDestroyed() {
        return !isAlive();
    }

    public void attack(Destructible target) {
        if (!this.isAlive()) {
            System.out.println(name + " cannot attack because they are defeated.");
            return;
        }

        int rawDamage = this.damage + this.weapon.getDamage();
        System.out.println(name + " attacks the target!");
        target.takeDamage(rawDamage);
    }

    public void attack(Destructible target, int bonusDamage) {
        if (!this.isAlive()) {
            System.out.println(name + " cannot attack because they are defeated.");
            return;
        }

        int rawDamage = this.damage + this.weapon.getDamage() + bonusDamage;
        System.out.println(name + " uses a boosted attack! (+" + bonusDamage + " bonus damage)");
        target.takeDamage(rawDamage);
    }

    public void displayCharacterDetails() {
        System.out.println("\n--- " + name.toUpperCase() + " ---");
        System.out.println("Class: " + characterClass);
        System.out.println("Level: " + level);
        System.out.println("Status: " + (isAlive() ? "Active" : "Defeated"));
        System.out.println("Health Points: " + healthPoints + "/" + maxHealthPoints);
        System.out.println("Base Damage: " + damage);
        System.out.println("Defense: " + defense);
        System.out.println("Weapon: " + weapon.getInfo());
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    public int getDefense() {
        return defense;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public int getLevel() {
        return level;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public int getMaxHealthPoints() {
        return maxHealthPoints;
    }

    public String getCharacterClass() {
        return characterClass;
    }

    public void setHealthPoints(int hp) {
        if (hp < 0) {
            this.healthPoints = 0;
        } else if (hp > maxHealthPoints) {
            this.healthPoints = maxHealthPoints;
        } else {
            this.healthPoints = hp;
        }
    }
}
