
package TreasureHunt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import TreasureHunt.Player;

public class SaveDataToFile {

    private Player player;
    private final String filename = "playerData.txt";

    public SaveDataToFile(Player player) {
        this.player = player;
    }

    public void saveData() {
        try (FileOutputStream fos = new FileOutputStream(filename);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            String playerName = player.getPlayerName();
            int health = player.getPlayerHealth();
            int coins = player.getCoins();

            oos.writeObject(playerName);
            oos.writeObject(health);
            oos.writeObject(coins);

            System.out.println("Player data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving player data: " + e.getMessage());
        }
    }

    public void readData() {
        try (FileInputStream fis = new FileInputStream(filename);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            String playerName = (String) ois.readObject();
            int health = (Integer) ois.readObject();
            int coins = (Integer) ois.readObject();

            System.out.println("========== SAVED PLAYER DATA ==========");
            System.out.println("Player Name: " + playerName);
            System.out.println("Health: " + health);
            System.out.println("Coins: " + coins);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading player data: " + e.getMessage());
        }
    }
}
