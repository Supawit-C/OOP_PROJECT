package com.rpg.project;

public class HealthPotion implements Consumable {
    private String name;
    private int healAmount;
    private int quantity;

    public HealthPotion(String name, int healAmount, int quantity) {
        this.name = name;
        this.healAmount = healAmount;
        this.quantity = quantity;
    }

    @Override
    public void use(Character user) {
        if (quantity <= 0) {
            System.out.println(name + " is out of stock!");
            return;
        }
        if (user.isDestroyed()) {
            System.out.println(user.getName() + " cannot be healed (defeated).");
            return;
        }

        int before = user.getHealthPoints();
        int after = Math.min(before + healAmount, user.getMaxHealthPoints());
        user.setHealthPoints(after);
        quantity--;

        if (user instanceof Mage) {
            ((Mage) user).recoverMana(10);
        }

        System.out.println("🧪 " + user.getName() + " uses " + name + "!");
        System.out.println("Health restored: " + before + " → " + after + " (+" + (after - before) + ")");
        System.out.println(name + " remaining: " + quantity);
    }

    public void displayPotionDetails() {
        System.out.println("\n--- " + name.toUpperCase() + " ---");
        System.out.println("Healing Power: " + healAmount + " HP");
        System.out.println("Quantity: " + quantity);
        System.out.println("Type: Consumable");
    }

    public String getName() {
        return name;
    }

    public int getHealAmount() {
        return healAmount;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = Math.max(0, quantity);
    }

    public void addQuantity(int amount) {
        this.quantity += amount;
    }
}
