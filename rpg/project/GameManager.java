package com.rpg.project;

import java.util.Map;
import java.util.Random;

public class GameManager {
    private Character player;
    private Destructible currentTarget;
    private final InputHelper input;
    private final SaveLoadManager saveLoadManager;
    private final Random random;
    private HealthPotion potion;
    private int gold;
    private int defeatedEnemies;
    private boolean running;

    public GameManager() {
        input = new InputHelper();
        saveLoadManager = new SaveLoadManager();
        random = new Random();
        potion = new HealthPotion("Health Potion", 40, 2);
        gold = 0;
        defeatedEnemies = 0;
        running = true;
    }

    public void start() {
        System.out.println("====================================");
        System.out.println("       WELCOME TO TEXTQUEST RPG     ");
        System.out.println("====================================");

        setupGame();
        gameLoop();
    }

    private void setupGame() {
        System.out.println("1. New Game");
        System.out.println("2. Load Game");

        int choice = input.readIntInRange("Choose: ", 1, 2);

        if (choice == 2) {
            if (!loadGame()) {
                System.out.println("Starting a new game instead...\n");
                createNewPlayer();
            }
        } else {
            createNewPlayer();
        }
    }

    private void createNewPlayer() {
        String name = input.readNonEmptyString("Enter your character name: ");
        System.out.println("Choose class:");
        System.out.println("1. Warrior");
        System.out.println("2. Mage");

        int classChoice = input.readIntInRange("Class: ", 1, 2);

        if (classChoice == 1) {
            Weapon sword = new Weapon("Iron Sword", "Melee", 12, "Power Slash");
            player = new Warrior(name, 1, 160, 18, 6, 5, sword);
        } else {
            Weapon staff = new Weapon("Apprentice Staff", "Magic", 15, "Magic Missile");
            player = new Mage(name, 1, 120, 20, 4, 60, staff);
        }

        potion = new HealthPotion("Health Potion", 40, 2);
        gold = 0;
        defeatedEnemies = 0;
        currentTarget = null;

        System.out.println("\nNew hero created successfully!");
        showStatus();
    }

    private void gameLoop() {
        while (running) {
            if (player == null) {
                System.out.println("No player found. Exiting game.");
                return;
            }

            if (player.isDestroyed()) {
                System.out.println("\n===== GAME OVER =====");
                System.out.println("Your hero has fallen.");
                return;
            }

            if (defeatedEnemies >= 3) {
                System.out.println("\n===== VICTORY =====");
                System.out.println("You defeated " + defeatedEnemies + " enemies and cleared the area!");
                return;
            }

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Show Status");
            System.out.println("2. Explore");
            System.out.println("3. Attack");
            System.out.println("4. Special / Boosted Attack");
            System.out.println("5. Use Health Potion");
            System.out.println("6. Save Game");
            System.out.println("7. Load Game");
            System.out.println("0. Exit");

            int choice = input.readIntInRange("Choose: ", 0, 7);

            switch (choice) {
                case 1:
                    showStatus();
                    break;
                case 2:
                    explore();
                    break;
                case 3:
                    attackTarget(false);
                    break;
                case 4:
                    attackTarget(true);
                    break;
                case 5:
                    potion.use(player);
                    break;
                case 6:
                    saveLoadManager.save(player, potion, gold, defeatedEnemies);
                    break;
                case 7:
                    loadGame();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thanks for playing.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void showStatus() {
        System.out.println("\n========== HERO STATUS ==========");
        player.displayCharacterDetails();
        System.out.println("Gold: " + gold);
        System.out.println("Enemies Defeated: " + defeatedEnemies + "/3");
        System.out.println("Potion Count: " + potion.getQuantity());

        if (currentTarget == null) {
            System.out.println("Current Target: None");
        } else if (currentTarget instanceof Character) {
            Character enemy = (Character) currentTarget;
            System.out.println("Current Target: " + enemy.getName() + " (HP: " + enemy.getHealthPoints() + "/" + enemy.getMaxHealthPoints() + ")");
        } else if (currentTarget instanceof WoodenBox) {
            WoodenBox box = (WoodenBox) currentTarget;
            System.out.println("Current Target: " + box.getName() + (box.isDestroyed() ? " (Destroyed)" : " (Still standing)"));
        }
    }

    private void explore() {
        int event = random.nextInt(100);

        if (event < 55) {
            if (random.nextBoolean()) {
                currentTarget = new Goblin();
            } else {
                currentTarget = new Orc();
            }
            Character enemy = (Character) currentTarget;
            System.out.println("\n⚔ You encountered an enemy: " + enemy.getName());
            enemy.displayCharacterDetails();
        } else {
            currentTarget = new WoodenBox(
                "Wooden Supply Box",
                60,
                random.nextBoolean(),
                "Gold and potions",
                10 + random.nextInt(21),
                1 + random.nextInt(2)
            );
            System.out.println("\n📦 You found a destructible object: " + ((WoodenBox) currentTarget).getName());
            ((WoodenBox) currentTarget).displayBoxDetails();
        }
    }

    private void attackTarget(boolean boosted) {
        if (currentTarget == null) {
            System.out.println("There is no target. Explore first.");
            return;
        }

        if (currentTarget.isDestroyed()) {
            System.out.println("This target is already destroyed. Explore again.");
            return;
        }

        if (boosted) {
            System.out.println("\n>>> Boosted Action <<<");
            if (player instanceof Warrior) {
                player.attack(currentTarget);
            } else {
                player.attack(currentTarget, 8);
            }
        } else {
            player.attack(currentTarget);
        }

        if (currentTarget instanceof Character) {
            Character enemy = (Character) currentTarget;
            if (enemy.isDestroyed()) {
                Enemy defeated = (Enemy) enemy;
                defeatedEnemies++;
                gold += defeated.getGoldReward();
                System.out.println("You defeated " + defeated.getName() + "!");
                System.out.println("Reward: +" + defeated.getGoldReward() + " gold");
                currentTarget = null;
            } else {
                System.out.println("\nThe enemy fights back!");
                enemy.attack(player);
            }
        } else if (currentTarget instanceof WoodenBox) {
            WoodenBox box = (WoodenBox) currentTarget;
            if (box.isDestroyed() && box.claimReward()) {
                gold += box.getGoldReward();
                potion.addQuantity(box.getPotionReward());
                System.out.println("You gained " + box.getGoldReward() + " gold and " + box.getPotionReward() + " potion(s).");
                currentTarget = null;
            }
        }
    }

    private boolean loadGame() {
        Map<String, String> data = saveLoadManager.load();
        if (data == null) {
            return false;
        }

        String name = data.get("name");
        String className = data.get("class");
        int hp = parseOrDefault(data.get("hp"), 100);
        gold = parseOrDefault(data.get("gold"), 0);
        defeatedEnemies = parseOrDefault(data.get("defeatedEnemies"), 0);
        int potionCount = parseOrDefault(data.get("potions"), 2);

        if ("Warrior".equalsIgnoreCase(className)) {
            Weapon sword = new Weapon("Iron Sword", "Melee", 12, "Power Slash");
            player = new Warrior(name, 1, 160, 18, 6, 5, sword);
        } else {
            Weapon staff = new Weapon("Apprentice Staff", "Magic", 15, "Magic Missile");
            player = new Mage(name, 1, 120, 20, 4, 60, staff);
            int mana = parseOrDefault(data.get("mana"), 60);
            ((Mage) player).setMana(mana);
        }

        player.setHealthPoints(hp);
        potion = new HealthPotion("Health Potion", 40, potionCount);
        currentTarget = null;

        System.out.println("\nSave data restored.");
        showStatus();
        return true;
    }

    private int parseOrDefault(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
