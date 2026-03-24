package com.rpg.project;

public class Weapon {
    private String name;
    private String type;
    private int damage;
    private String ability;

    public Weapon(String name, String type, int damage, String ability) {
        this.name = name;
        this.type = type;
        this.damage = damage;
        this.ability = ability;
    }

    public int getDamage() {
        return damage;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getAbility() {
        return ability;
    }

    public String getInfo() {
        return name + " (Type: " + type + ", Damage: " + damage + ", Ability: " + ability + ")";
    }
}
