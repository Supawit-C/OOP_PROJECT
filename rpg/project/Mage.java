package com.rpg.project;

public class Mage extends Character {
    private int mana;
    private int maxMana;

    public Mage(String name, int level, int hp, int dmg, int def, int mana, Weapon w) {
        super(name, level, hp, dmg, def, w, "Mage");
        this.mana = mana;
        this.maxMana = mana;
    }

    @Override
    public void attack(Destructible target) {
        if (!this.isAlive()) {
            System.out.println(getName() + " cannot attack.");
            return;
        }

        if (mana < 10) {
            System.out.println(getName() + " tries to cast Magic Missile, but lacks mana!");
            return;
        }

        System.out.println(getName() + " casts Magic Missile! ✨");
        mana -= 10;

        int rawDamage = getDamage() + getWeapon().getDamage();
        target.takeDamage(rawDamage);
    }

    public void recoverMana(int amount) {
        mana += amount;
        if (mana > maxMana) {
            mana = maxMana;
        }
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        if (mana < 0) {
            this.mana = 0;
        } else if (mana > maxMana) {
            this.mana = maxMana;
        } else {
            this.mana = mana;
        }
    }

    @Override
    public void displayCharacterDetails() {
        super.displayCharacterDetails();
        System.out.println("Mana: " + mana + "/" + maxMana);
    }
}
