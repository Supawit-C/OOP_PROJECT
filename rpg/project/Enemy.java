package com.rpg.project;

public abstract class Enemy extends Character {
    private int goldReward;

    public Enemy(String name, int level, int hp, int damage, int defense, Weapon weapon, String characterClass, int goldReward) {
        super(name, level, hp, damage, defense, weapon, characterClass);
        this.goldReward = goldReward;
    }

    public int getGoldReward() {
        return goldReward;
    }
}
