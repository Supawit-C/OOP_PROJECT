package com.rpg.project;

public interface Destructible {
    void takeDamage(int amount);
    boolean isDestroyed();
}
