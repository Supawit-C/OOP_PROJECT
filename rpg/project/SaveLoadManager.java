package com.rpg.project;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class SaveLoadManager {
    private static final String FILE_NAME = "savegame.txt";

    public void save(Character player, HealthPotion potion, int gold, int defeatedEnemies) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            writer.println("name=" + player.getName());
            writer.println("class=" + player.getCharacterClass());
            writer.println("hp=" + player.getHealthPoints());
            writer.println("gold=" + gold);
            writer.println("defeatedEnemies=" + defeatedEnemies);
            writer.println("potions=" + potion.getQuantity());

            if (player instanceof Mage) {
                writer.println("mana=" + ((Mage) player).getMana());
            }

            System.out.println("Game saved successfully to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error saving game: " + e.getMessage());
        }
    }

    public Map<String, String> load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No save file found.");
            return null;
        }

        Map<String, String> data = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    data.put(parts[0], parts[1]);
                }
            }
            System.out.println("Game loaded successfully from " + FILE_NAME);
            return data;
        } catch (IOException e) {
            System.out.println("Error loading game: " + e.getMessage());
            return null;
        }
    }
}
