package com.rpg.project;

public class WoodenBox implements Destructible {
    private String name;
    private int hp;
    private int maxHp;
    private boolean locked;
    private String contains;
    private int goldReward;
    private int potionReward;
    private boolean opened;

    public WoodenBox(String name, int hp, boolean locked, String contains) {
        this(name, hp, locked, contains, 10, 1);
    }

    public WoodenBox(String name, int hp, boolean locked, String contains, int goldReward, int potionReward) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.locked = locked;
        this.contains = contains;
        this.goldReward = goldReward;
        this.potionReward = potionReward;
        this.opened = false;
    }

    @Override
    public void takeDamage(int amount) {
        if (isDestroyed()) {
            System.out.println(name + " is already destroyed.");
            return;
        }

        hp -= amount;
        if (hp < 0) {
            hp = 0;
        }

        System.out.println(name + " takes " + amount + " damage!");
        System.out.println(name + " HP: " + hp + "/" + maxHp);

        if (isDestroyed()) {
            System.out.println("📦 " + name + " is DESTROYED!");
        }
    }

    @Override
    public boolean isDestroyed() {
        return hp <= 0;
    }

    public void breakOpen() {
        if (!isDestroyed()) {
            System.out.println("Cannot open " + name + " - it's still intact!");
            return;
        }
        if (locked) {
            System.out.println("🔓 The lock broke! " + name + " breaks open!");
        } else {
            System.out.println(name + " opens easily.");
        }
        System.out.println("Contents revealed: " + contains);
    }

    public boolean claimReward() {
        if (!isDestroyed()) {
            System.out.println("Destroy the box first before claiming rewards.");
            return false;
        }
        if (opened) {
            System.out.println("Rewards from " + name + " have already been claimed.");
            return false;
        }
        opened = true;
        breakOpen();
        return true;
    }

    public void displayBoxDetails() {
        System.out.println("\n--- " + name.toUpperCase() + " (WOODEN BOX) ---");
        System.out.println("Status: " + (isDestroyed() ? "Destroyed" : "Intact"));
        System.out.println("Health: " + hp + "/" + maxHp);
        System.out.println("Locked: " + (locked ? "Yes" : "No"));
        System.out.println("Contains: " + contains);
    }

    public String getName() {
        return name;
    }

    public int getGoldReward() {
        return goldReward;
    }

    public int getPotionReward() {
        return potionReward;
    }
}
